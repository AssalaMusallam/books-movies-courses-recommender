# Recommender System - Books, Movies & Courses


A multithreaded, generic recommendation engine that generates personalized suggestions for books, movies, and courses. The system loads CSV data concurrently, computes statistical summaries using a custom Collector, and produces a unified recommendations file for all users. JUnit tests
validate CSV loading, file generation, and internal logic.
---

## Features

### 1. Generic Recommendation Engine

Implemented using: `Recommender<T extends Item<T>>`

The Recommender now supports stable, offset-based pagination, allowing you to retrieve recommendations in distinct rounds (e.g., Top 3, Next 3, etc.).

Supports:

- Any item type (Book, Movie, Course)
- Any user profile
- Any filtering predicate


Uses parallel streams to:

- Rank items by score for each user
- Select the top 3 highest-scoring items
- Generate personalized recommendations automatically
- Divide recommendations into different rounds

Uses parallel streams to:

- Rank items by score for each user

- Skip previous results using the offset N parameter

- Select the next batch of 3 highest scoring items

- Generate personalized recommendations automatically

---

### 2. Multithreaded CSV Loading

The CSVReader loads:

- `book.csv`
- `movies.csv`
- `courses.csv`
- `user.csv`

Each file is processed in its own thread using Thread.join(), allowing:

- Faster startup

- Non-blocking file loading

- Improved performance on large datasets

---

### 3. Statistics Collector

A custom StatisticsCollector is used to efficiently process item streams.

Collects:

- Mean rating
- Median rating
- Variance
- Category diversity (unique genres, actors, etc.)

The summary is appended to the generated output file.

---

### 4. Recommendations Writer

The RecommendationsWriter is structured to handle multiple batches.

Automatically:

- Iterates over all users.

- Generates and writes Round 1 (Top 3) and Round 2 (Next 3) of recommendations for each category.

- Writes structured entries for Books, Movies, and Courses.

- Appends statistical summaries for each batch.

- Produces clean text formatting.

Output file location: `/output/recommendations.txt`

---

### 5. Test Automation (JUnit 5)

Tests ensure that:

- CSV files load correctly
- Output directory is created
- Recommendation file is generated (now containing two distinct batches per user)
- File is not empty
- Unit tests for Recommender are updated to correctly use the new offset parameter (usually set to 0 for the first round).

Example assertions:


`assertTrue(Files.exists(outputFile));`

`assertTrue(Files.size(outputFile) > 0);`


Test classes include:

- `RecommenderTest`
- `RecommendationsTest`
- `CSVReaderTest`
- `BookTest`, `MovieTest`, `CourseTest`, `UserTest`
- `StatisticsTest`


## Project Structure
```├── main/
 │   ├── java/
 │   │   ├── items/         
 │   │   │   ├── Book.java
 │   │   │   ├── Movie.java
 │   │   │   ├── Course.java
 │   │   │   ├── User.java
 │   │   │   └── Item.java
 │   │   ├── Recommender/   
 │   │   │   ├── Recommender.java
 │   │   │   └── Recommendations.java
 │   │   ├── Utils/         
 │   │   │   ├── CSVReader.java
 │   │   │   └── RecommendationsWriter.java
 │   │   └── Statistics/    
 │   │       ├── Statistics.java
 │   │       └── StatisticsCollector.java
 │   └── resources/
 │       └── data/
 │           ├── book.csv
 │           ├── movies.csv
 │           ├── courses.csv
 │           └── user.csv
 └── test/
     └── java/
         ├── RecommenderTest.java
         ├── RecommendationsTest.java
         ├── CSVReaderTest.java
         ├── ItemsTest.java
         └── StatisticsTest.java
```



---

## Input CSV Format

- **Books (book.csv):** id,title,rating,author,genre,goodreadsUrl
- **Movies (movies.csv):** id,title,rating,director,genre,mainActor,duration,imdbLink
- **Courses (courses.csv):** id,title,rating,instructor,duration,difficulty
- **Users (user.csv):** id,name,preferredGenres;list,minRating,favoriteAuthor,favoriteDirector,favoriteInstructor,favoriteActor

---

## Running the Project

### 1. Add CSV Files
Place all CSVs into: `src/main/resources/data/`

### 2. Run the Test Suite
This will:

- Load all CSV data
- Generate recommendations
- Produce `/output/recommendations.txt`

Command: `mvn test`

Output file location: `/output/recommendations.txt`

---

## Sample Output

**Top Recommendations for Alice (First round)**

**Books:**

Harry Potter and the Sorcerer's Stone ,Rating: 4.9

(J.K. Rowling, Fantasy, https://www.goodreads.com/book/show/42844155-harry-potter-and-the-philosopher-s-stone?ref=nav_sb_ss_1_8)

The Alchemist ,Rating: 4.7

(Paulo Coelho, Fiction, https://www.goodreads.com/book/show/18144590-the-alchemist?ref=nav_sb_ss_1_8)

The Hobbit ,Rating: 4.6

(J.R.R. Tolkien, Fantasy, https://www.goodreads.com/book/show/17157681-the-hobbit-part-one?ref=nav_sb_ss_2_8)

Mean: 4.73, Median: 4.70, Variance: 0.02, Diversity: 2

...

**Next Recommendations for Alice (Second round)**

**Books:**

1984 ,Rating: 4.9

(George Orwell, Dystopian, https://www.goodreads.com/book/show/61439040-1984?ref=nav_sb_ss_1_4)

To Kill a Mockingbird ,Rating: 4.8

(Harper Lee, Classic, https://www.goodreads.com/book/show/56916837-to-kill-a-mockingbird?ref=nav_sb_ss_1_12)

Effective Java ,Rating: 4.8

(Joshua Bloch, Programming, https://www.goodreads.com/book/show/34927404-effective-java?ref=nav_sb_ss_1_14)

Mean: 4.83, Median: 4.80, Variance: 0.00, Diversity: 3

...

---

## Technologies Used

- Java 21+
- Maven
- JUnit 5
- Parallel Streams
- Multithreaded file loading
- Custom Collector APIs
---
## UML Class Diagram

![UML Class Diagram](Modul/READMEFiles/UML1.jpg)

## Sequence Diagrams

![Sequence Diagram](Modul/READMEFiles/SQ01.jpg)
![Sequence Diagram](Modul/READMEFiles/SQ02.jpg)# books-movies-courses-recommender
