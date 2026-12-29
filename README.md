# Online Examination System — Assignment 2

## Project description
A Java console application for managing an online examination. It stores open, multiple-choice, and true/false questions, registers candidates, checks answers, calculates scores, and demonstrates searching, filtering, sorting, encapsulation, inheritance, polymorphism, and object-method overriding.

## Class hierarchy
```text
Question
├── MultipleChoiceQuestion
└── TrueFalseQuestion

Candidate
Exam (contains ArrayList<Question> and ArrayList<Candidate>)
Main (demonstrates the application)
```

## Requirements
- **Data abstraction:** Exam exposes public operations while hiding its internal lists.
- **Data pool:** ArrayList<Question> and ArrayList<Candidate> store objects.
- **Searching:** findCandidateByEmail() and searchQuestions().
- **Filtering:** getQuestionsByType(), getPassedCandidates(), getQuestionsWithMinPoints(), getCandidatesWithMinScore().
- **Sorting:** manual bubble sort by candidate score, candidate name, and question points.
- **Encapsulation:** private fields, validated setters, and defensive copies.
- **Inheritance:** MultipleChoiceQuestion and TrueFalseQuestion extend Question.
- **Polymorphism:** Exam stores Question references and calls overridden methods at runtime (dynamic binding).
- **Object methods:** toString(), equals(), and hashCode() are overridden in five classes: Question, MultipleChoiceQuestion, TrueFalseQuestion, Candidate, and Exam. Main does not override these methods.

## Run in IntelliJ IDEA
1. Open this repository as a project.
2. Set Project SDK to JDK 21 or newer.
3. Keep the six Java files in the src folder and in the default package.
4. Run Main.java.

The project uses basic Java constructs only: no Stream API, lambdas, Comparator, interfaces, abstract classes, enums, or HashMap.

## Sample output
The following is the exact console output produced by Main with the current source files:

```text
========== 1. CREATING QUESTIONS (INHERITANCE) ==========
Question{type='Open', text='Which keyword creates a new object?', points=2}
Question{type='Open', text='What is the default value of an int field?', points=1}
Question{type='Open', text='Which method is the entry point of a Java program?', points=2}
Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]
Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]
Question{type='True/False', text='Java supports inheritance between classes.', points=2}, answers=[true/false]
Question{type='True/False', text='A private field can be accessed directly from every class.', points=1}, answers=[true/false]

========== 2. POLYMORPHISM ==========
Question variable contains: Multiple choice
Answer B is correct: true

========== 3. CREATING EXAM AND ADDING QUESTIONS ==========
Duplicate question refused: Which keyword creates a new object?
Exam{title='Java Basics Exam', duration=90 min, passing=60%, questions=7, candidates=0, maxScore=13}
Questions of 'Java Basics Exam':
  1. Question{type='Open', text='Which keyword creates a new object?', points=2}
  2. Question{type='Open', text='What is the default value of an int field?', points=1}
  3. Question{type='Open', text='Which method is the entry point of a Java program?', points=2}
  4. Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]
  5. Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]
  6. Question{type='True/False', text='Java supports inheritance between classes.', points=2}, answers=[true/false]
  7. Question{type='True/False', text='A private field can be accessed directly from every class.', points=1}, answers=[true/false]
Polymorphic loop: actual subclass methods are called for each Question object.
Open | sample answer check: false
Open | sample answer check: false
Open | sample answer check: false
Multiple choice | sample answer check: true
Multiple choice | sample answer check: false
True/False | sample answer check: false
True/False | sample answer check: false

========== 4. REGISTERING CANDIDATES ==========
Duplicate candidate refused: aigerim@astanait.edu.kz
Candidates of 'Java Basics Exam':
  Candidate{name='Aigerim Sadykova', email='aigerim@astanait.edu.kz', score=0}
  Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=0}
  Candidate{name='Dana Nurlanova', email='dana@astanait.edu.kz', score=0}
  Candidate{name='Arman Kenzhe', email='arman@astanait.edu.kz', score=0}
  Candidate{name='Madina Omarova', email='madina@astanait.edu.kz', score=0}

========== 5. TAKING THE EXAM ==========
Aigerim Sadykova: 13/13 points (100.00%) -> PASSED
Timur Bekov: 10/13 points (76.92%) -> PASSED
Dana Nurlanova: 11/13 points (84.62%) -> PASSED
Arman Kenzhe: 5/13 points (38.46%) -> FAILED
Madina Omarova: 13/13 points (100.00%) -> PASSED

========== 6. SEARCHING ==========
Found by e-mail: Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=10}
Missing e-mail result: null
Questions containing 'keyword':
  Question{type='Open', text='Which keyword creates a new object?', points=2}
  Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]
  Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]

========== 7. FILTERING ==========
Passed candidates:
  Candidate{name='Aigerim Sadykova', email='aigerim@astanait.edu.kz', score=13}
  Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=10}
  Candidate{name='Dana Nurlanova', email='dana@astanait.edu.kz', score=11}
  Candidate{name='Madina Omarova', email='madina@astanait.edu.kz', score=13}
Multiple-choice questions:
  Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]
  Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]
Questions worth at least 2 points:
  Question{type='Open', text='Which keyword creates a new object?', points=2}
  Question{type='Open', text='Which method is the entry point of a Java program?', points=2}
  Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]
  Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]
  Question{type='True/False', text='Java supports inheritance between classes.', points=2}, answers=[true/false]

========== 8. SORTING ==========
Candidates before score sorting:
Candidates of 'Java Basics Exam':
  Candidate{name='Aigerim Sadykova', email='aigerim@astanait.edu.kz', score=13}
  Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=10}
  Candidate{name='Dana Nurlanova', email='dana@astanait.edu.kz', score=11}
  Candidate{name='Arman Kenzhe', email='arman@astanait.edu.kz', score=5}
  Candidate{name='Madina Omarova', email='madina@astanait.edu.kz', score=13}
Candidates by score (highest first):
Candidates of 'Java Basics Exam':
  Candidate{name='Aigerim Sadykova', email='aigerim@astanait.edu.kz', score=13}
  Candidate{name='Madina Omarova', email='madina@astanait.edu.kz', score=13}
  Candidate{name='Dana Nurlanova', email='dana@astanait.edu.kz', score=11}
  Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=10}
  Candidate{name='Arman Kenzhe', email='arman@astanait.edu.kz', score=5}
Candidates by name:
Candidates of 'Java Basics Exam':
  Candidate{name='Aigerim Sadykova', email='aigerim@astanait.edu.kz', score=13}
  Candidate{name='Arman Kenzhe', email='arman@astanait.edu.kz', score=5}
  Candidate{name='Dana Nurlanova', email='dana@astanait.edu.kz', score=11}
  Candidate{name='Madina Omarova', email='madina@astanait.edu.kz', score=13}
  Candidate{name='Timur Bekov', email='timur@astanait.edu.kz', score=10}
Questions before points sorting:
Questions of 'Java Basics Exam':
  1. Question{type='Open', text='Which keyword creates a new object?', points=2}
  2. Question{type='Open', text='What is the default value of an int field?', points=1}
  3. Question{type='Open', text='Which method is the entry point of a Java program?', points=2}
  4. Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]
  5. Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]
  6. Question{type='True/False', text='Java supports inheritance between classes.', points=2}, answers=[true/false]
  7. Question{type='True/False', text='A private field can be accessed directly from every class.', points=1}, answers=[true/false]
Questions by points (lowest first):
Questions of 'Java Basics Exam':
  1. Question{type='Open', text='What is the default value of an int field?', points=1}
  2. Question{type='True/False', text='A private field can be accessed directly from every class.', points=1}, answers=[true/false]
  3. Question{type='Open', text='Which keyword creates a new object?', points=2}
  4. Question{type='Open', text='Which method is the entry point of a Java program?', points=2}
  5. Question{type='Multiple choice', text='Which keyword refers to the current object?', points=2}, options=[A) super, B) static, C) this, D) final]
  6. Question{type='True/False', text='Java supports inheritance between classes.', points=2}, answers=[true/false]
  7. Question{type='Multiple choice', text='Which keyword creates an object?', points=3}, options=[A) class, B) new, C) this, D) void]

========== 9. EQUALS() AND HASHCODE() ==========
c1 == candidateCopy: false
c1.equals(candidateCopy): true
Hash codes are equal: true
c1.equals(differentCandidate): false
q1 == openCopy: false
q1.equals(openCopy): true

========== 10. ENCAPSULATION ==========
Error: points must be greater than 0. Value 0 was rejected.
Error: e-mail 'invalid-email' is not valid (it must contain @).
Error: duration must be greater than 0. Value -5 was rejected.
Questions in exam after removing from returned copy: 7
Original question count was: 7
Exam duration remains: 90
First question points remain: 2
```
