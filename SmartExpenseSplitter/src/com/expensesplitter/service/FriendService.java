
package com.expensesplitter.service;

import java.util.ArrayList;
import com.expensesplitter.model.Friend;

public class FriendService 
{

    private ArrayList<Friend> friends = new ArrayList<>();
    
    public ArrayList<Friend> getFriends()
    {
        return friends;
    }


public void addFriend(Friend friend) {

    if (friend.getFriendName() == null
            || friend.getFriendName().trim().isEmpty()) {

        System.out.println("Friend name cannot be empty.");
        return;
    }

    if (findFriendByName(friend.getFriendName()) != null) {

        System.out.println("Friend already exists!");
        return;
    }

    friends.add(friend);
    System.out.println("Friend added successfully!");
}


public void displayFriends()
{

    if (friends.isEmpty()) {
        System.out.println("No friends added yet.");
        return;
    }

    for (Friend friend : friends) {

        System.out.println(
            "ID: " + friend.getFriendId()
            + " | Name: " + friend.getFriendName()
        );

    }
}

public Friend findFriendByName(String friendName) 
{

    for (Friend friend : friends) {

        if (friend.getFriendName().equalsIgnoreCase(friendName)) {
            return friend;
        }

    }

    return null;
}


}
