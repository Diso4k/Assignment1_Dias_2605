# Social Media Networking Platform

Assignments 1 and 2 - Object-Oriented Programming (Java)

A console model of a social network. It shows classes and objects, data abstraction,
encapsulation, inheritance, polymorphism, a data pool, and filtering, searching and sorting.

## Class structure

```
Likeable (interface)
   |
Post (abstract) ---------+-- TextPost
                         +-- PhotoPost
                         +-- VideoPost

Profile ----------------+-- BusinessProfile
                         +-- VerifiedProfile

SocialNetwork   - holds the profiles and works with all posts
DataPool        - creates the sample data (9 profiles, 20 posts)
Main            - demonstrates every feature
```

## Assignment 2 requirements

| Requirement | Where |
| --- | --- |
| Data abstraction | `Likeable` interface and abstract class `Post` |
| Data pool | `DataPool.createSampleNetwork()`, `SocialNetwork.getAllPosts()` |
| Filtering | `SocialNetwork.filterPostsBy...()`, `filterProfilesBy...()` |
| Searching | `searchPostsByKeyword()`, `searchProfilesByName()`, `findProfile()` |
| Sorting | `sortPostsBy...()`, `sortProfilesBy...()` using `Comparator` and `Comparable` |
| Encapsulation | private fields, validation in setters, read-only lists, unique usernames |
| Inheritance | `TextPost`, `PhotoPost`, `VideoPost` extend `Post`; `BusinessProfile`, `VerifiedProfile` extend `Profile` |
| Polymorphism | `calculateEngagementScore()`, `getPostType()`, `getInfluenceScore()`, `getProfileType()` |
| equals / hashCode / toString | overridden in every class that adds new fields |

## How to run

1. Install JDK 8+ and IntelliJ IDEA
2. Clone the repository and open it in IntelliJ
3. Mark `src` as the Sources Root
4. Run `Main.main()`

or from the terminal:

```bash
javac -d out src/*.java
java -cp out Main
```
