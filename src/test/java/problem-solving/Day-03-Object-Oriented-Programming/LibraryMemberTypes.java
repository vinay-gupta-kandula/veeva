package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q7. Library Member Types – Tough
 *
 * Problem:
 * Model a library using an abstract Member class with getLoanLimit().
 * StudentMember may borrow at most 3 books; FacultyMember at most 10.
 * Use polymorphism to determine whether a request is Allowed or Denied.
 *
 * Input:
 * Member type S or F; requested number of books
 *
 * Expected Output:
 * Allowed or Denied
 *
 * Test Case 1:
 * Input:
 * S 3
 *
 * Output:
 * Allowed
 *
 * Test Case 2:
 * Input:
 * F 11
 *
 * Output:
 * Denied
 */

import java.util.Scanner;

abstract class Member {
    public abstract int getLoanLimit();
}

class StudentMember extends Member {
    @Override
    public int getLoanLimit() {
        return 3;
    }
}

class FacultyMember extends Member {
    @Override
    public int getLoanLimit() {
        return 10;
    }
}

public class LibraryMemberTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        int requestedBooks = sc.nextInt();
        Member member = type.equals("S") ? new StudentMember() : new FacultyMember();
        System.out.println(requestedBooks >= 0 && requestedBooks <= member.getLoanLimit()
                ? "Allowed" : "Denied");
        sc.close();
    }
}
