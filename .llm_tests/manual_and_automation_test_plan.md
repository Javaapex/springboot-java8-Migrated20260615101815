**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assertions |
| --- | --- | --- |
| `Application` | CommandLineRunner | `RestTemplate` creation, `Quote` retrieval |
| `GreetingController` | REST endpoint for greetings | `Greeting` object creation, `template` usage |
| `HelloController` | REST endpoint for various operations | `TopicService` usage, `String` manipulation |

### Automated Test Plan

#### Integration/API Checks

* `RestTemplate` creation and usage
* `Quote` retrieval from external API
* `TopicService` usage

#### Regression Suite

* `GreetingController` endpoint testing
* `HelloController` endpoint testing
* `TopicService` usage testing

### Manual Test Cases

#### Top User Flows

1. **Greeting Flow**
	* Step 1: Send GET request to `/` endpoint
	* Step 2: Verify response contains `Greeting` object with correct `name` and `counter` values
	* Expected Result: `Hello, World!` (or provided name)
2. **Quote Flow**
	* Step 1: Send GET request to `/` endpoint
	* Step 2: Verify response contains `Quote` object with correct `text` and `author` values
	* Expected Result: Random quote from external API
3. **Topic Flow**
	* Step 1: Send GET request to `/topics` endpoint
	* Step 2: Verify response contains list of `Topic` objects with correct `id` and `name` values
	* Expected Result: List of topics

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `RestTemplate` usage ( potential changes in `RestTemplate` behavior)
	+ `TopicService` usage ( potential changes in `TopicService` implementation)
	+ `String` manipulation ( potential changes in `String` methods or behavior)
	+ `LocalDate` and `LocalTime` usage ( potential changes in `java.time` package)