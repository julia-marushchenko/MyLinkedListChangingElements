/**
 *  Java program to demonstrate how replace elements of the LinkedList.
 */

package com.lists;

import java.util.LinkedList;
import java.util.List;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating LinkedList with strings
        List<String> list = new LinkedList<>();

        // Adding elements to the list
        list.add("Coffee");
        list.add("Tee");
        list.add("Smoothie");
        list.add("Milkshake");

        // Printing variables of the list to console
        System.out.println(list);

        // Replacing element indexed 3 with string value 'Late Machiato'
        list.set(2, "Late Machiato");

        // Printing variables of the list to console
        System.out.println(list);

        // Adding element with value 'Filter Coffee' to the list
        list.add("Filter Coffee");

        // Printing variables of the list to console
        System.out.println(list);

        // Replacing element indexed 4 with string value 'Americano'
        list.set(4, "Americano");

        // Printing variables of the list to console
        System.out.println(list);

    }
}