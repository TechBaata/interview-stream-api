# Java Stream API interview practice

Work through 85 numbered Java 8 Stream API questions from the original revision and 14 additional senior-level exercises. Each class has a `main` method, the question, sample input and output, complexity, edge cases, and an alternative where it teaches a different technique.

## Run the examples

Use Maven 3.6.3+ and JDK 8 or later. The build targets Java 8 APIs and bytecode.

```sh
mvn clean verify
java -cp target/classes com.techbaata.streams.numbers.Q009NumberSum
java -cp target/classes com.techbaata.streams.employees.Q047AboveAverageSalary
java -cp target/classes com.techbaata.streams.advanced.Q091CustomMeanCollector
```

`mvn clean verify` compiles the project and invokes all 99 entry points, checking their complete standard output against the expected fixtures. To run one question in IntelliJ IDEA, Eclipse or VS Code, import the root `pom.xml` as a Maven project and run that class's `main`. The example code has zero external runtime dependencies. JUnit is used only for verification.

Several examples use shared [sample fixtures](src/main/java/com/techbaata/streams/model/Samples.java). Employee output prints names so grouping and ordering are easy to read. In complexity notes, `n` generally means input size, `k` denotes distinct values, groups or the requested top-K bound, and hash-based estimates assume well-distributed keys.

## Question index

### Numbers and collections

1. [Find all even numbers](src/main/java/com/techbaata/streams/numbers/Q001EvenNumbers.java)
2. [Find duplicate elements](src/main/java/com/techbaata/streams/numbers/Q002DuplicateNumbers.java)
3. [Remove duplicate elements](src/main/java/com/techbaata/streams/numbers/Q003DistinctNumbers.java)
4. [Find the frequency of every number](src/main/java/com/techbaata/streams/numbers/Q004NumberFrequency.java)
5. [Find the maximum and minimum numbers](src/main/java/com/techbaata/streams/numbers/Q005NumberExtrema.java)
6. [Find the second-highest distinct number](src/main/java/com/techbaata/streams/numbers/Q006SecondHighest.java)
7. [Find the third-smallest distinct number](src/main/java/com/techbaata/streams/numbers/Q007ThirdSmallest.java)
8. [Find the top three highest distinct numbers](src/main/java/com/techbaata/streams/numbers/Q008TopThreeNumbers.java)
9. [Find the sum of all numbers](src/main/java/com/techbaata/streams/numbers/Q009NumberSum.java)
10. [Find the average of all numbers](src/main/java/com/techbaata/streams/numbers/Q010NumberAverage.java)
11. [Find numbers greater than the average](src/main/java/com/techbaata/streams/numbers/Q011AboveAverageNumbers.java)
12. [Partition numbers into even and odd](src/main/java/com/techbaata/streams/numbers/Q012EvenOddPartition.java)
13. [Find numbers starting with 1](src/main/java/com/techbaata/streams/numbers/Q013StartsWithOne.java)
14. [Find the intersection of two lists](src/main/java/com/techbaata/streams/numbers/Q014ListIntersection.java)
15. [Merge two lists and remove duplicates](src/main/java/com/techbaata/streams/numbers/Q015DistinctUnion.java)
16. [Find elements present in one list but not another](src/main/java/com/techbaata/streams/numbers/Q016ListDifference.java)
17. [Get count, sum, min, max and average in one operation](src/main/java/com/techbaata/streams/numbers/Q017NumberStatistics.java)

### Strings and characters

18. [Find the frequency of each character](src/main/java/com/techbaata/streams/strings/Q018CharacterFrequency.java)
19. [Find the first non-repeating character](src/main/java/com/techbaata/streams/strings/Q019FirstNonRepeating.java)
20. [Find the first repeated character](src/main/java/com/techbaata/streams/strings/Q020FirstRepeated.java)
21. [Find all duplicate characters](src/main/java/com/techbaata/streams/strings/Q021DuplicateCharacters.java)
22. [Remove duplicate characters from a string](src/main/java/com/techbaata/streams/strings/Q022DistinctCharacters.java)
23. [Convert strings to uppercase and sort](src/main/java/com/techbaata/streams/strings/Q023UppercaseAndSort.java)
24. [Find the longest string](src/main/java/com/techbaata/streams/strings/Q024LongestString.java)
25. [Group strings by length](src/main/java/com/techbaata/streams/strings/Q025GroupByLength.java)
26. [Group strings by their first character](src/main/java/com/techbaata/streams/strings/Q026GroupByInitial.java)
27. [Join strings with a delimiter](src/main/java/com/techbaata/streams/strings/Q027JoinStrings.java)
28. [Find the frequency of each word in a sentence](src/main/java/com/techbaata/streams/strings/Q028WordFrequency.java)
29. [Check whether a string is a palindrome](src/main/java/com/techbaata/streams/strings/Q029Palindrome.java)
30. [Check whether two strings are anagrams](src/main/java/com/techbaata/streams/strings/Q030Anagram.java)
31. [Count vowels in a string](src/main/java/com/techbaata/streams/strings/Q031VowelCount.java)
32. [Reverse each word in a sentence](src/main/java/com/techbaata/streams/strings/Q032ReverseWords.java)

### Employees

33. [Find employees earning more than 80,000 rupees](src/main/java/com/techbaata/streams/employees/Q033SalaryOver80000.java)
34. [Extract employee names](src/main/java/com/techbaata/streams/employees/Q034EmployeeNames.java)
35. [Sort employees by salary in descending order](src/main/java/com/techbaata/streams/employees/Q035SalaryDescending.java)
36. [Sort employees by department, then salary descending](src/main/java/com/techbaata/streams/employees/Q036DepartmentThenSalary.java)
37. [Find the highest-paid employee](src/main/java/com/techbaata/streams/employees/Q037HighestPaid.java)
38. [Find the second-highest distinct salary](src/main/java/com/techbaata/streams/employees/Q038SecondDistinctSalary.java)
39. [Find all employees earning the second-highest salary](src/main/java/com/techbaata/streams/employees/Q039EmployeesWithSecondSalary.java)
40. [Group employees by department](src/main/java/com/techbaata/streams/employees/Q040EmployeesByDepartment.java)
41. [Count employees in each department](src/main/java/com/techbaata/streams/employees/Q041DepartmentCounts.java)
42. [Find the average salary in each department](src/main/java/com/techbaata/streams/employees/Q042AverageSalaryByDepartment.java)
43. [Find the department with the highest average salary](src/main/java/com/techbaata/streams/employees/Q043HighestDepartmentAverage.java)
44. [Find the total salary of each department](src/main/java/com/techbaata/streams/employees/Q044DepartmentPayroll.java)
45. [Find the highest-paid employee in each department](src/main/java/com/techbaata/streams/employees/Q045HighestPaidByDepartment.java)
46. [Find the names of employees in each department](src/main/java/com/techbaata/streams/employees/Q046NamesByDepartment.java)
47. [Find employees earning more than the average salary](src/main/java/com/techbaata/streams/employees/Q047AboveAverageSalary.java)
48. [Find the department with the most employees](src/main/java/com/techbaata/streams/employees/Q048LargestDepartment.java)
49. [Partition employees based on salary](src/main/java/com/techbaata/streams/employees/Q049SalaryPartition.java)
50. [Find the top two highest-paid employees in each department](src/main/java/com/techbaata/streams/employees/Q050TopTwoByDepartment.java)
51. [Find employees having the same salary](src/main/java/com/techbaata/streams/employees/Q051EmployeesWithSameSalary.java)
52. [Group employees by department and then by age](src/main/java/com/techbaata/streams/employees/Q052DepartmentAndAge.java)
53. [Find all unique department names](src/main/java/com/techbaata/streams/employees/Q053DistinctDepartments.java)
54. [Find salary statistics for each department](src/main/java/com/techbaata/streams/employees/Q054DepartmentSalaryStatistics.java)

### Collectors

55. [Find only numbers that occur exactly once](src/main/java/com/techbaata/streams/collectors/Q055ExactlyOnce.java)
56. [Find the most frequently occurring element](src/main/java/com/techbaata/streams/collectors/Q056MostFrequent.java)
57. [Sort numbers by frequency in descending order](src/main/java/com/techbaata/streams/collectors/Q057SortByFrequency.java)
58. [Group anagrams together](src/main/java/com/techbaata/streams/collectors/Q058AnagramGroups.java)
59. [Count even and odd numbers separately](src/main/java/com/techbaata/streams/collectors/Q059ParityCounts.java)
60. [Convert a list into an unmodifiable list in Java 8](src/main/java/com/techbaata/streams/collectors/Q060UnmodifiableList.java)

### Maps

61. [Convert a list of employees into a map from ID to name](src/main/java/com/techbaata/streams/maps/Q061EmployeeIdToName.java)
62. [Convert employee ID to the entire employee object](src/main/java/com/techbaata/streams/maps/Q062EmployeeIdToObject.java)
63. [Handle duplicate keys by keeping the highest-paid employee in each department](src/main/java/com/techbaata/streams/maps/Q063MergeDuplicateKeys.java)
64. [Sort a map by its values](src/main/java/com/techbaata/streams/maps/Q064SortMapByValues.java)
65. [Filter a map based on values](src/main/java/com/techbaata/streams/maps/Q065FilterMap.java)
66. [Merge two maps and add values for common keys](src/main/java/com/techbaata/streams/maps/Q066SumMapValues.java)

### Flattening and real-world data

67. [Flatten a list of lists](src/main/java/com/techbaata/streams/flatmap/Q067FlattenLists.java)
68. [Extract unique products from multiple orders](src/main/java/com/techbaata/streams/flatmap/Q068UniqueOrderProducts.java)
69. [Get the total quantity sold for each product](src/main/java/com/techbaata/streams/flatmap/Q069TotalQuantityByProduct.java)
70. [Convert entities into DTOs](src/main/java/com/techbaata/streams/realworld/Q070EmployeeDtos.java)
71. [Remove null values from a list](src/main/java/com/techbaata/streams/realworld/Q071RemoveNulls.java)
72. [Group successful transactions by customer and count each group](src/main/java/com/techbaata/streams/realworld/Q072SuccessfulTransactionsByCustomer.java)
73. [Calculate total successful transaction amount using BigDecimal](src/main/java/com/techbaata/streams/realworld/Q073SuccessfulTransactionTotal.java)
74. [Find the most recent transaction of every customer](src/main/java/com/techbaata/streams/realworld/Q074LatestTransactionByCustomer.java)
75. [Implement pagination using streams](src/main/java/com/techbaata/streams/realworld/Q075StreamPagination.java)

### Advanced and tricky Stream operations

76. [Generate the first ten natural numbers](src/main/java/com/techbaata/streams/advanced/Q076NaturalNumbers.java)
77. [Find prime numbers between 1 and 100](src/main/java/com/techbaata/streams/advanced/Q077Primes.java)
78. [Find the missing number in a sequence](src/main/java/com/techbaata/streams/advanced/Q078MissingNumber.java)
79. [Generate the Fibonacci series using streams](src/main/java/com/techbaata/streams/advanced/Q079Fibonacci.java)
80. [Find the product of all numbers using reduce](src/main/java/com/techbaata/streams/advanced/Q080ProductReduction.java)
81. [Find the factorial of a number](src/main/java/com/techbaata/streams/advanced/Q081Factorial.java)
82. [Check whether employees satisfy a condition](src/main/java/com/techbaata/streams/advanced/Q082EmployeePredicates.java)
83. [Calculate the sum of squares of even numbers](src/main/java/com/techbaata/streams/advanced/Q083EvenSquares.java)
84. [Convert a primitive array into a list](src/main/java/com/techbaata/streams/advanced/Q084BoxPrimitiveArray.java)
85. [Safely retrieve an employee using Optional](src/main/java/com/techbaata/streams/optional/Q085OptionalEmployeeLookup.java)

### Senior-level extensions

86. [Count words with a concurrent collector and display them in key order](src/main/java/com/techbaata/streams/parallel/Q086ParallelWordCounts.java)
87. [Safely use all three arguments of reduce in parallel](src/main/java/com/techbaata/streams/parallel/Q087ParallelLengthReduction.java)
88. [Preserve encounter order after parallel mapping](src/main/java/com/techbaata/streams/parallel/Q088ParallelEncounterOrder.java)
89. [Flatten present Optional values using Java 8](src/main/java/com/techbaata/streams/optional/Q089FlattenOptionals.java)
90. [Build complete sliding windows from a random-access list](src/main/java/com/techbaata/streams/advanced/Q090SlidingWindows.java)
91. [Implement a mergeable collector for the mean](src/main/java/com/techbaata/streams/advanced/Q091CustomMeanCollector.java)
92. [Compute a median without integer overflow when averaging the two middle values](src/main/java/com/techbaata/streams/advanced/Q092Median.java)
93. [Join employees to a department label using an indexed lookup](src/main/java/com/techbaata/streams/advanced/Q093IndexedJoin.java)
94. [Split an ordered range and verify partition coverage](src/main/java/com/techbaata/streams/advanced/Q094SpliteratorSplit.java)
95. [Keep each department while counting its employees above a pay threshold in Java 8](src/main/java/com/techbaata/streams/advanced/Q095DownstreamFiltering.java)
96. [Find the top three numbers without sorting the whole input](src/main/java/com/techbaata/streams/advanced/Q096TopKWithHeap.java)
97. [Compute sum and count in one primitive stream traversal](src/main/java/com/techbaata/streams/advanced/Q097SharedAggregation.java)
98. [Measure how many candidates a short-circuiting sequential search evaluates](src/main/java/com/techbaata/streams/advanced/Q098LazySearch.java)
99. [Read lines with a resource-owning stream and close the stream with try-with-resources](src/main/java/com/techbaata/streams/advanced/Q099FileLineStream.java)

## Stream fundamentals

A stream describes a single traversal from a source, through zero or more intermediate stages, to a terminal operation. Intermediate stages build the pipeline lazily. The terminal operation requests elements and produces a value or performs an action.

```java
long total = employees.stream()                       // source
        .filter(e -> e.getDepartment().equals("IT"))    // intermediate
        .mapToLong(Employee::getSalary)                // intermediate
        .sum();                                       // terminal
```

| Operation | Interview point |
| --- | --- |
| `filter`, `map`, `flatMap` | Select, transform one-to-one, or expand each input to zero or more outputs. |
| `distinct`, `sorted` | Stateful operations. Distinct uses equality and preserves the first encounter for ordered streams. Sorting generally needs the full finite input. |
| `limit`, `skip` | Take or discard an encounter-order prefix on ordered streams. Put a bound before sorting an infinite source. |
| `anyMatch`, `allMatch`, `noneMatch`, `findFirst`, `findAny` | Short-circuiting terminal operations. The traversal can stop once the answer is known. |
| `reduce`, `collect` | Combine values with an associative reduction or build mutable result containers with a collector. |
| `mapToInt`, `mapToLong`, `mapToDouble` | Use primitive pipelines for sums, averages and statistics without boxing each intermediate value. |

A pipeline can fuse stateless stages. For example, with `filter().map().findFirst()`, a sequential traversal can filter and map individual elements as needed until it finds a result. Sorting and ordered parallel operations can add buffering or coordination. A `Spliterator` traverses the source and may split it into parts. Its characteristics describe properties such as encounter order or a known size.

## Interview questions and answers

**Can a stream be reused?** A terminal operation consumes that stream pipeline. Invoke `stream()` on the original collection again or use a supplier that constructs a fresh stream. A stream sourced from a file also needs resource management.

**What does short-circuiting do with empty input?** `anyMatch` yields false. `allMatch` and `noneMatch` yield true. `findFirst` and `findAny` return an empty Optional. A short-circuiting operation cannot guarantee termination on every infinite source. For example, finding a non-existent match may require unbounded traversal.

**When should I use `findFirst` or `findAny`?** Use `findFirst` when encounter order matters. Use `findAny` when any qualifying result is acceptable, which gives a parallel implementation more freedom.

**What makes a three-argument `reduce` safe?** Its identity is neutral for the combiner. The combiner is associative and compatible with the accumulator. In a string length total, both the accumulator and combiner work in units of length. Subtraction is an example of a non-associative combiner.

**When should I use `collect` instead of mutating a `reduce` identity?** Use `collect` for mutable state, such as a list or a statistics accumulator. Its supplier creates fresh partial containers, and the combiner merges them. An externally shared mutable identity can corrupt parallel reductions.

**What are the parts of a collector?** The supplier creates the container, the accumulator adds a value, the combiner joins partial containers, and the finisher converts the container to the result. `IDENTITY_FINISH`, `UNORDERED`, and `CONCURRENT` describe capabilities the engine can use. A concurrent accumulator must support overlapping updates when the engine uses a shared container.

**How do `groupingBy` and `partitioningBy` differ?** Grouping classifies into keys supplied by the classifier. Partitioning applies a Boolean predicate and produces both true and false keys. Add a downstream collector such as `counting`, `mapping`, or `maxBy` to reduce each bucket during the collection.

**What happens when `toMap` gets a duplicate key?** Without a merge function it throws. When duplicates are expected, define a rule such as sum, newest wins, or keep the highest score. In parallel, use a merge that produces the intended result regardless of partitioning. Use `groupingBy` when you need all the values.

**Does a collector guarantee order or mutability?** Choose a map supplier such as `LinkedHashMap::new` for encounter order or `TreeMap::new` for key order. `Collectors.toList()` makes no promise about the list implementation or mutability. For a Java 8 unmodifiable list, collect fresh contents and wrap them using `collectingAndThen`.

**How do `map` and `peek` differ?** `map` transforms elements. `peek` observes elements as they are consumed, chiefly for debugging. Short-circuiting or pipeline optimizations may prevent some elements from passing through an observation stage. Keep business effects out of intermediate operations.

**What is non-interference?** Avoid modifying the data source during traversal unless the source explicitly supports concurrent modification. Avoid relying on shared mutable state in intermediate functions. A plain `HashSet` captured in a parallel filter can suffer data races and can give order-dependent answers.

**When is parallel processing likely to help?** Look for large, efficiently splittable sources, significant CPU work per item, and cheap associative combination. Small inputs, blocking calls, ordered short-circuiting, and contention can erase the benefit. Benchmark representative workloads with JMH. Use `forEachOrdered` when a terminal side effect must run in encounter order.

**How does `groupingByConcurrent` differ from `groupingBy`?** It permits concurrent accumulation and provides an unordered collector. The returned map is concurrent. A returned bucket value, such as a list, does not automatically become thread-safe for later mutations.

**What is the difference between distinct and occurring exactly once?** For `[1, 2, 2, 3]`, distinct produces `[1, 2, 3]`. A frequency count followed by a count-equals-one filter produces `[1, 3]`.

**Should I sort to get the maximum or top K?** Use `max` for a single winner in linear time. For top K, full sorting costs O(n log n). A bounded heap costs O(n log(k + 1)) plus ordering the final k elements. Decide how to handle duplicates and ties first.

**How do I handle missing or null values?** Use `Optional` for absent query results and `orElseGet` for a lazily computed fallback. Filter nullable elements before operations that cannot accept them. In Java 8, `optional.map(Stream::of).orElseGet(Stream::empty)` produces zero or one values for `flatMap`.

**What goes wrong with primitive arrays?** `Stream.of(intArray)` emits one element of type `int[]`. `Arrays.stream(intArray)` emits an `IntStream`. Call `boxed()` only when a result such as a `List<Integer>` requires objects.

**Can all numeric aggregations use `int` or `double`?** Widen before multiplying integers, use exact arithmetic or `BigInteger` when overflow matters, and use `BigDecimal` created from decimal strings for exact monetary values. Floating-point reductions can change slightly with association order.

**What is a stream's encounter order?** An ordered source such as a list defines an element sequence. An unordered source such as `HashSet` does not promise one. `unordered()` relaxes an order guarantee and may enable optimizations. It does not shuffle data.

**When should a stream be closed?** Close resource-owning streams such as `Files.lines` with try-with-resources. Collection streams typically own no external resource. A terminal operation does not by itself close a file stream.

## Java version differences

| Java | APIs relevant to these exercises |
| --- | --- |
| 8 | Streams, primitive streams, `Collectors`, `Spliterator`, `Optional` |
| 9 | `takeWhile`, `dropWhile`, bounded `iterate`, `Stream.ofNullable`, `Optional.stream`, downstream `filtering` and `flatMapping` |
| 10 | `Collectors.toUnmodifiableList`, `toUnmodifiableSet`, `toUnmodifiableMap` |
| 12 | `Collectors.teeing` |
| 16 | `Stream.toList` (unmodifiable result), `mapMulti` |

## Checked arithmetic

The original numeric fixture sums to **240** across eight values, giving **30.0**. Values strictly above that mean are **[40, 50, 60]**. The sum of the squares of its even values, including duplicates, is **9,600**.

The employee fixture totals **485,000**. Its mean is about **80,833.33**. IT totals **260,000** and averages about **86,666.67**. Finance has the highest departmental average at **95,000**.

## Java 8 references

- [Stream package documentation](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)
- [Collector contract](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Collector.html)
- [Spliterator contract](https://docs.oracle.com/javase/8/docs/api/java/util/Spliterator.html)
