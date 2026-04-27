package service;

import algorithms.similarity.GraphSimilarityEngine;
import algorithms.similarity.IGraphSimilarity;
import graph.Graph;

public class SimilarityService {

    private final IGraphSimilarity similarityEngine;

    public SimilarityService() {
    	//class GraphSimilarityEngine implmenets, 
    	//interface IGraphSimilarity 
    	//note: class is instantiated, and that instance can be referenced through the interface type.
        this.similarityEngine = new GraphSimilarityEngine();
    }

    public double compare(Graph g1, Graph g2) {
    	//hence interface type similarityEngine works here
        return similarityEngine.compare(g1, g2);
    }
    
}