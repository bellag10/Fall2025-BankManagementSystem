package edu.utsa.cs3443.bankmanagementsystemfx.model;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {

    //Data structures for storing all the members (ArrayList of members)
    //ArrayList of all Tellers

    ArrayList<Member> members; //Collection of Members (aggregation or composition)
    ArrayList<Teller> tellers; //Collection of Tellers (aggregation or composition)

    public Bank() {
        this.members = new ArrayList<>();
        this.tellers = new ArrayList<>();
    }

    public void loadMembersFromFile() {
        String fileName = "data/members.txt";
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] elements = line.split(",");
                Member member = new Member(elements[0], elements[1], elements[2], elements[3], elements[4], elements[5], Double.valueOf(elements[6]));
                members.add(member);
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void loadTellersFromFile() {
        String fileName = "data/tellers.txt";
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] elements = line.split(",");
                Teller teller = new Teller(elements[0], elements[1], elements[2], elements[3], elements[4], elements[5], Integer.valueOf(elements[6]));
                tellers.add(teller);
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Member> getMembers() {
        return members;
    }
    public ArrayList<Teller> getTellers() {
        return tellers;
    }

    public Member findMember(String accountNumber) {
        for(Member member : members) {
            if(member.getAccountNumber().equals(accountNumber)) {
                return member;
            }
        }
        return null;
    }

    public boolean isMember(String accountNumber) {
        return (findMember(accountNumber) != null);
    }

    public boolean removeMember(String accountNumber) {
        if(isMember(accountNumber)) {
            Member me1 = findMember(accountNumber);
            members.remove(me1);
            //If we were using a DB -> make a query to the DB to remove a record
            //IF you wanted a local arrayList of the updated list of members, then you would read from DB
            saveMemberDataToFile();
            loadMembersFromFile();
            return true;
        }
        return false;
    }

    private void saveMemberDataToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("data/tellers.txt"));
            for(Member member : members) {
                bw.write(convertMemberToLine(member));
                bw.newLine();
            }
            bw.close();
        }
        catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private String convertMemberToLine(Member member) {
        return member.getFirstName() + "," + member.getLastName() + "," + member.getEmail() + "," +
                member.getPhoneNumber() + "," + member.getPinCode() + "," + member.getBalance();
    }


    //TODO:  Adding a new member to the ArrayList members

    //TODO: Removing a member from the ArrayList

    //TODO: Method to print all the members with their information

}
