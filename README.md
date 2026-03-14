# Skill 3 – HQL: Sorting, Pagination & Aggregates

## Project Structure
```
HibernateSkill3/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/university/hibernate/
        │   ├── Main.java
        │   ├── model/
        │   │   └── Product.java
        │   ├── util/
        │   │   └── HibernateUtil.java
        │   └── dao/
        │       └── ProductDAO.java
        └── resources/
            └── hibernate.cfg.xml
```

## Prerequisites
- Java 17
- MySQL running on localhost:3306
- Spring Tool Suite 4 (STS) or Eclipse

## Setup Steps
1. Import as Maven project in STS
2. Update MySQL credentials in hibernate.cfg.xml
3. Run Main.java as Java Application

## HQL Tasks Covered
- Task 3: Sort by price ASC / DESC
- Task 4: Sort by quantity DESC
- Task 5: Pagination (setFirstResult / setMaxResults)
- Task 6: COUNT, GROUP BY, MIN, MAX aggregates
- Task 7: GROUP BY description
- Task 8: WHERE with BETWEEN for price range
- Task 9: LIKE patterns (starts, ends, contains, exact length)
