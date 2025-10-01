package com.example.solid;

/**
 * Standalone entrypoint for the Strategy use-case.
 * Run as: java -cp out com.example.solid.strategy.StrategyMain
 */
public class StrategyMain {
    public static void main(String[] args) {
        System.out.println("=== STRATEGY - Single Package Demo ===");

        // Create MusicPlayer with initial strategy
        MusicPlayer player = new MusicPlayer(new ClassicalStrategy());
        player.play("Piano Concerto");

        // Switch strategies at runtime
        player.setStrategy(new BassBoostStrategy());
        player.play("Electronic Dance");

        player.setStrategy(new RockStrategy());
        player.play("Guitar Solo");

        player.setStrategy(new JazzStrategy());
        player.play("Sax Nights");

        System.out.println("=== STRATEGY demo finished ===");
    }
}
