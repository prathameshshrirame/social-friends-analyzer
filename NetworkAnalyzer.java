import java.util.*;

public class NetworkAnalyzer {
    Map<Integer, ?> users;
    Map<Integer, Set<Integer>> friendships;
    public NetworkAnalyzer(
            Map<Integer, ?> users,
            Map<Integer, Set<Integer>> friendships) {

        this.users = users;
        this.friendships = friendships;    
    }
    public void usersWithNoFriends() {
    System.out.println("\n--- USERS WITH NO FRIENDS ---");
    boolean found = false;
    for (int id : users.keySet()) {
        if (!friendships.containsKey(id) || friendships.get(id).isEmpty()) {
            System.out.println("User ID: " + id);
            found = true;
        }
    }
    if (!found) {
        System.out.println("No users without friends found.");
    }
}
public void maximumConnections() {
    System.out.println("\n--- MAXIMUM CONNECTIONS ---");
    int max = -1;
    for (int id : users.keySet()) {
        int count = 0;
        if (friendships.containsKey(id)) {
            count = friendships.get(id).size();
        }
        if (count > max) {
            max = count;
        }
    }
    if (users.isEmpty()) {
        System.out.println("No registered users.");
        return;
    }
    System.out.println("Maximum Friends: " + max);
    System.out.println("User(s) with maximum connections:");
    for (int id : users.keySet()) {
        int count = 0;
        if (friendships.containsKey(id)) {
            count = friendships.get(id).size();
        }
        if (count == max) {
            System.out.println("User ID: " + id);
        }
    }
}// network statistics poor or good
public void networkStatistics() {
    System.out.println("\n--- NETWORK STATISTICS ---");
    int totalUsers = users.size();
    int totalConnections = 0;
    int maxConnections = 0;
    for (int id : users.keySet()) {
        int count = 0;
        if (friendships.containsKey(id)) {
            count = friendships.get(id).size();
        }
        totalConnections += count;
        if (count > maxConnections) {
            maxConnections = count;
        }
    }
    // Each friendship is stored for both users
    int totalFriendships = totalConnections / 2;
    double average = 0;

    if (totalUsers > 0) {
        average = (double) totalConnections / totalUsers;
    }

    System.out.println("Total Registered Users: " + totalUsers);
    System.out.println("Total Friendships: " + totalFriendships);
    System.out.println("Maximum Connections: " + maxConnections);
    System.out.printf("Average Connections: %.2f%n", average);
}

public void checkConnectivity(Scanner sc) {
    System.out.println("\n--- NETWORK CONNECTIVITY ---");
    System.out.print("Enter First User ID: ");
    int start = sc.nextInt();
    System.out.print("Enter Second User ID: ");
    int end = sc.nextInt();
    if (!users.containsKey(start) || !users.containsKey(end)) {
        System.out.println("Invalid User ID.");
        return;
    }
    Queue<Integer> queue = new LinkedList<>();
    Set<Integer> visited = new HashSet<>();
    queue.add(start);
    visited.add(start);
    while (!queue.isEmpty()) {
        int current = queue.poll();
        if (current == end) {
            System.out.println("Users are connected.");
            return;
        }
        if (friendships.containsKey(current)) {
            for (int friend : friendships.get(current)) {
                if (!visited.contains(friend)) {
                    visited.add(friend);
                    queue.add(friend);
                }
            }
        }
    }
    System.out.println("Users are not connected.");
}

public void shortestPath(Scanner sc) {
    System.out.println("\n--- SHORTEST CONNECTION PATH ---");
    System.out.print("Enter Starting User ID: ");
    int start = sc.nextInt();
    System.out.print("Enter Destination User ID: ");
    int end = sc.nextInt();
    if (!users.containsKey(start) || !users.containsKey(end)) {
        System.out.println("Invalid User ID.");
        return;
    }
    Queue<Integer> queue = new LinkedList<>();
    Set<Integer> visited = new HashSet<>();
    Map<Integer, Integer> parent = new HashMap<>();
    queue.add(start);
    visited.add(start);
    parent.put(start, -1);
    while (!queue.isEmpty()) {
        int current = queue.poll();
        if (current == end) {
            break;
        }
        if (friendships.containsKey(current)) {
            for (int friend : friendships.get(current)) {
                if (!visited.contains(friend)) {
                    visited.add(friend);
                    parent.put(friend, current);
                    queue.add(friend);
                }
            }
        }
    }
    if (!visited.contains(end)) {
        System.out.println("No connection path found.");
        return;
    }
    List<Integer> path = new ArrayList<>();
    int current = end;
    while (current != -1) {
        path.add(current);
        current = parent.get(current);
    }
    Collections.reverse(path);
    System.out.println("Shortest Connection Path:");
    for (int i = 0; i < path.size(); i++) {
        System.out.print(path.get(i));
        if (i < path.size() -1) {
            System.out.print(" -> ");
        }
    }
    System.out.println("\nTotal Connections: " + (path.size() - 1));
}
}
