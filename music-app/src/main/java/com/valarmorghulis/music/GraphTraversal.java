package com.valarmorghulis.music;

import java.util.*;

/**
 * @class GraphTraversal
 * @brief Provides methods for graph traversal and analysis based on artist collaborations.
 *
 * @details This class includes BFS and DFS implementations to find paths between artists,
 * explore all connections, and identify connected components in the graph.
 */
public class GraphTraversal {

    /**
     * @brief Manages the artist data used for graph traversal.
     */
    private ArtistManager artistManager;

    /**
     * @brief Constructor for the GraphTraversal class.
     * 
     * @param artistManager The manager that provides access to artist data.
     */
    public GraphTraversal(ArtistManager artistManager) {
        this.artistManager = artistManager;
    }

    /**
     * @brief Finds the shortest path between two artists using BFS.
     * 
     * @param startArtistName The name of the starting artist.
     * @param targetArtistName The name of the target artist.
     * @return A list of artists representing the shortest path, or an empty list if no path exists.
     */
    public List<Artist> bfs(String startArtistName, String targetArtistName) {
        Artist start = artistManager.getArtist(startArtistName);
        Artist target = artistManager.getArtist(targetArtistName);

        if (start == null || target == null) {
            return Collections.emptyList();
        }

        Queue<List<Artist>> queue = new LinkedList<>();
        Set<Artist> visited = new HashSet<>();

        List<Artist> path = new ArrayList<>();
        path.add(start);
        queue.add(path);
        visited.add(start);

        while (!queue.isEmpty()) {
            List<Artist> currentPath = queue.poll();
            Artist lastArtist = currentPath.get(currentPath.size() - 1);

            if (lastArtist.equals(target)) {
                return currentPath;
            }

            for (Artist neighbor : lastArtist.getCollaborations()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    List<Artist> newPath = new ArrayList<>(currentPath);
                    newPath.add(neighbor);
                    queue.add(newPath);
                }
            }
        }

        return Collections.emptyList(); // No path found
    }

    /**
     * @brief Finds a path between two artists using DFS.
     * 
     * @param startArtistName The name of the starting artist.
     * @param targetArtistName The name of the target artist.
     * @return A list of artists representing the path, or an empty list if no path exists.
     */
    public List<Artist> dfs(String startArtistName, String targetArtistName) {
        Artist start = artistManager.getArtist(startArtistName);
        Artist target = artistManager.getArtist(targetArtistName);

        if (start == null || target == null) {
            return Collections.emptyList();
        }

        Stack<List<Artist>> stack = new Stack<>();
        Set<Artist> visited = new HashSet<>();

        List<Artist> path = new ArrayList<>();
        path.add(start);
        stack.push(path);
        visited.add(start);

        while (!stack.isEmpty()) {
            List<Artist> currentPath = stack.pop();
            Artist lastArtist = currentPath.get(currentPath.size() - 1);

            if (lastArtist.equals(target)) {
                return currentPath;
            }

            for (Artist neighbor : lastArtist.getCollaborations()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    List<Artist> newPath = new ArrayList<>(currentPath);
                    newPath.add(neighbor);
                    stack.push(newPath);
                }
            }
        }

        return Collections.emptyList(); // No path found
    }

    /**
     * @brief Performs a BFS traversal from the given starting artist.
     * 
     * @param startArtistName The name of the starting artist.
     * @return A list of artists in the order they were visited.
     */
    public List<Artist> bfsTraversal(String startArtistName) {
        Artist start = artistManager.getArtist(startArtistName);

        if (start == null) {
            return Collections.emptyList();
        }

        Queue<Artist> queue = new LinkedList<>();
        Set<Artist> visited = new HashSet<>();
        List<Artist> traversalOrder = new ArrayList<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Artist current = queue.poll();
            traversalOrder.add(current);

            for (Artist neighbor : current.getCollaborations()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return traversalOrder;
    }

    /**
     * @brief Performs a DFS traversal from the given starting artist.
     * 
     * @param startArtistName The name of the starting artist.
     * @return A list of artists in the order they were visited.
     */
    public List<Artist> dfsTraversal(String startArtistName) {
        Artist start = artistManager.getArtist(startArtistName);

        if (start == null) {
            return Collections.emptyList();
        }

        Stack<Artist> stack = new Stack<>();
        Set<Artist> visited = new HashSet<>();
        List<Artist> traversalOrder = new ArrayList<>();

        stack.push(start);
        visited.add(start);

        while (!stack.isEmpty()) {
            Artist current = stack.pop();
            traversalOrder.add(current);

            for (Artist neighbor : current.getCollaborations()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    stack.push(neighbor);
                }
            }
        }

        return traversalOrder;
    }

    /**
     * @brief Finds all connected components in the artist graph.
     * 
     * @return A list of sets, where each set represents a connected component of artists.
     */
    public List<Set<Artist>> findConnectedComponents() {
        Collection<Artist> allArtists = artistManager.getAllArtists();
        Set<Artist> visited = new HashSet<>();
        List<Set<Artist>> connectedComponents = new ArrayList<>();

        for (Artist artist : allArtists) {
            if (!visited.contains(artist)) {
                Set<Artist> component = new HashSet<>();
                Queue<Artist> queue = new LinkedList<>();
                queue.add(artist);
                visited.add(artist);

                while (!queue.isEmpty()) {
                    Artist current = queue.poll();
                    component.add(current);

                    for (Artist neighbor : current.getCollaborations()) {
                        if (!visited.contains(neighbor)) {
                            visited.add(neighbor);
                            queue.add(neighbor);
                        }
                    }
                }

                connectedComponents.add(component);
            }
        }

        return connectedComponents;
    }
}
