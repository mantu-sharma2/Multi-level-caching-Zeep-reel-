# ZeepReel Multi-Level Cache System

A Java implementation of a multi-level caching system for movie search functionality, demonstrating LRU (Least Recently Used) and LFU (Least Frequently Used) cache strategies.

## Project Overview

This project implements a **3-tier caching system** for a movie search service:

- **L1 Cache**: Per-user LRU cache for personalized recent searches
- **L2 Cache**: Global LFU cache for popular search results
- **L3 Cache**: Full inventory database as fallback

## Architecture

```
User Search Request
       ↓
   L1 (User LRU) ← Personal recent results
       ↓ (miss)
   L2 (Global LFU) ← Popular results across all users
       ↓ (miss)
   L3 (Inventory) ← Full database
```

## File Structure

```
src/main/java/org/example/
├── Main.java           # Entry point with demo execution
├── Movie.java          # Movie entity with id, name, genre, title
├── User.java           # User entity with personal LRU cache
├── Inventory.java      # Movie database and user management
├── SearchService.java  # Multi-level search orchestration
├── LRU.java           # Least Recently Used cache implementation
└── LFU.java           # Least Frequently Used cache implementation
```

## Core Components

### 1. Movie.java

**Purpose**: Data model for movies

```java
public class Movie {
    String movieId;    // Unique identifier
    String name;       // Movie name
    String genre;      // Movie genre
    String title;      // Movie title/production house
}
```

### 2. User.java

**Purpose**: User entity with personal LRU cache

```java
public class User {
    String name;       // User name
    int age;          // User age
    LRU lru;          // Personal LRU cache (capacity: 5)
}
```

### 3. Inventory.java

**Purpose**: Central movie database and user management

```java
public class Inventory {
    List<Movie> movies;  // All movies in database
    List<User> users;    // All registered users

    // Methods:
    void addMovie(Movie movie)           // Add movie to database
    void addUser(User user)              // Register new user
    List<Movie> search(name, genre, title) // Search movies with filters
}
```

### 4. LRU.java

**Purpose**: Least Recently Used cache implementation

```java
public class LRU {
    List<Movie> lruCache;  // Cache storage (ArrayList)
    int capacity;          // Maximum cache size

    // Methods:
    List<Movie> search(name, genre, title)  // Search within cache
    void update(List<Movie> movies)         // Add/refresh movies in cache
    void printLRUCache()                    // Display cache contents
}
```

**LRU Eviction Policy**:

- When cache is full and new items are added, remove the least recently used item
- Recently accessed items are moved to the end of the list

### 5. LFU.java

**Purpose**: Least Frequently Used cache implementation

```java
public class LFU {
    List<Movie> lfuCache;           // Cache storage
    Map<Movie, Integer> freq;       // Frequency tracking
    int capacity;                   // Maximum cache size

    // Methods:
    List<Movie> search(name, genre, title)  // Search within cache
    void update(List<Movie> movies)         // Add/update movies with frequency
    void printLFUCache()                    // Display cache contents
}
```

**LFU Eviction Policy**:

- When cache is full, remove the item with lowest access frequency
- Frequency is incremented on each access

### 6. SearchService.java

**Purpose**: Orchestrates multi-level search strategy

```java
public class SearchService {
    LFU lfu;           // Global LFU cache
    Inventory inventory; // Database reference

    // Main search method:
    List<Movie> searchL1L2L3(User user, name, genre, title)
}
```

**Search Flow**:

1. **L1 Search**: Check user's personal LRU cache
2. **L2 Search**: If L1 miss, check global LFU cache
3. **L3 Search**: If L2 miss, search full inventory
4. **Cache Updates**: Update both caches on successful finds

## Program Execution Flow

### Input Data Setup

```java
// Movies added to inventory
Movie("1", "Avengers", "Action", "Marvel")
Movie("2", "Avatar", "fantasy", "Hollywood")
Movie("3", "Avengers", "Action", "Hollywood")

// User created with personal LRU cache
User("manu", 20) // LRU capacity: 5

// SearchService with global LFU cache
SearchService(inventory, 20) // LFU capacity: 20
```

### Search Execution

```java
searchService.searchL1L2L3(user, "avengers", "action", null)
```

## Output Analysis

### First Search Execution

```
L1 Failed
L2 failed
result from inventory
Avengers from inventory
Avengers from inventory
Avengers from LFU
Avengers from LFU
Avengers From LRU
Avengers From LRU
```

**Explanation**:

1. **L1 Failed**: User's LRU cache is empty (first search)
2. **L2 failed**: Global LFU cache is empty (first search)
3. **result from inventory**: Found 2 "Avengers" movies in database
4. **Cache Updates**: Both movies added to LFU and user's LRU caches

### Second Search Execution

```
result from L1
Avengers from inventory
Avengers from inventory
Avengers from LFU
Avengers from LFU
Avengers From LRU
Avengers From LRU
```

**Explanation**:

1. **result from L1**: Found in user's LRU cache (cache hit!)
2. **Cache Refresh**: LRU cache updated to move accessed items to end
3. **Same Output**: Both caches show the same 2 movies

## Key Features

### 1. Multi-Level Caching Strategy

- **Personalization**: Each user has their own LRU cache
- **Global Optimization**: Shared LFU cache for popular results
- **Fallback**: Full database search when caches miss

### 2. Cache Eviction Policies

- **LRU**: Evicts least recently accessed items
- **LFU**: Evicts least frequently accessed items

### 3. Search Filtering

- Supports partial matching on name, genre, and title
- Case-insensitive search
- Null-safe filtering

### 4. Cache Warming

- Caches are populated on successful searches
- Both caches updated simultaneously for consistency

## Performance Benefits

1. **Reduced Database Load**: Cached results avoid full database scans
2. **Personalized Experience**: User-specific cache for relevant results
3. **Global Efficiency**: Popular results shared across users
4. **Scalability**: Multi-level approach handles varying access patterns

## Usage

1. **Compile**: `./gradlew build`
2. **Run**: `./gradlew run` or `java -cp build/classes/java/main org.example.Main`
3. **Customize**: Modify cache capacities in `User.java` (LRU) and `SearchService.java` (LFU)

## Design Patterns Demonstrated

- **Cache-Aside Pattern**: Application manages cache updates
- **Multi-Level Caching**: Hierarchical cache strategy
- **Strategy Pattern**: Different eviction policies (LRU vs LFU)
- **Template Method**: Consistent search flow across cache levels

This implementation serves as an excellent example for system design interviews, demonstrating understanding of caching strategies, performance optimization, and scalable architecture patterns.
