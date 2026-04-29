package service;

import algorithms.similarity.GraphSimilarityEngine;
import algorithms.similarity.IGraphSimilarity;
import graph.Graph;
import graph.Node;

public class SimilarityService<T extends Node> {

    private final IGraphSimilarity<T> similarityEngine;

    public SimilarityService() {
    	//class GraphSimilarityEngine implmenets, 
    	//interface IGraphSimilarity 
    	//note: class is instantiated, and that instance can be referenced through the interface type.
        this.similarityEngine = new GraphSimilarityEngine<>();
    }

    public double compare(Graph<T> g1, Graph<T> g2) {
    	//hence interface type similarityEngine works here
        return similarityEngine.compare(g1, g2);
    }
    
}