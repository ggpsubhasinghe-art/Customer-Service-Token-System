/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokensystem;

/**
 *
 * @author geeth
 */





import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TokenQueueManager {
    private final Queue<Token> waitingQueue = new LinkedList<>();
    private final List<Token> allTokens = new ArrayList<>();

    private Token currentServingToken;
    private int nextTokenNumber = 1;

    public Token addCustomer(String customerName, String serviceType) {
        Token token = new Token(nextTokenNumber++, customerName, serviceType);
        waitingQueue.add(token);
        allTokens.add(token);
        return token;
    }

    public Token serveNext() {
        if (currentServingToken != null && currentServingToken.getStatus() == Token.Status.SERVING) {
            currentServingToken.setStatus(Token.Status.COMPLETED);
        }

        Token next = waitingQueue.poll();
        if (next != null) {
            next.setStatus(Token.Status.SERVING);
            currentServingToken = next;
        } else {
            currentServingToken = null;
        }
        return currentServingToken;
    }

    public boolean serveSpecificToken(Token target) {
        if (target == null || !waitingQueue.contains(target)) {
            return false;
        }
        if (currentServingToken != null && currentServingToken.getStatus() == Token.Status.SERVING) {
            currentServingToken.setStatus(Token.Status.COMPLETED);
        }
        waitingQueue.remove(target);
        target.setStatus(Token.Status.SERVING);
        currentServingToken = target;
        return true;
    }

    public boolean removeWaitingToken(Token target) {
        if (target == null) {
            return false;
        }
        boolean removed = waitingQueue.remove(target);
        if (removed) {
            target.setStatus(Token.Status.SKIPPED);
        }
        return removed;
    }

    public Token skipCurrentToken() {
        if (currentServingToken != null && currentServingToken.getStatus() == Token.Status.SERVING) {
            currentServingToken.setStatus(Token.Status.SKIPPED);
            currentServingToken = null;
            return serveNext();
        }
        return null;
    }

    public void resetSystem() {
        waitingQueue.clear();
        allTokens.clear();
        currentServingToken = null;
        nextTokenNumber = 1;
    }

    public Token getCurrentServingToken() {
        return currentServingToken;
    }

    public List<Token> getWaitingTokens() {
        return new ArrayList<>(waitingQueue);
    }

    public int getWaitingCount() {
        return waitingQueue.size();
    }

    public int getTotalAddedCount() {
        return allTokens.size();
    }

    public long getServedCount() {
        return allTokens.stream().filter(t -> t.getStatus() == Token.Status.COMPLETED).count();
    }
}