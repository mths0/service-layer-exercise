package com.mths0.servicelayerexcersice.Service;

import com.mths0.servicelayerexcersice.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {

    private ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles() {
        return newsArticles;
    }

    public void addNewsArticle(NewsArticle newsArticle) {
        newsArticle.setPublished(false); // to enforce false to isPublished
        newsArticles.add(newsArticle);
    }

    public boolean updateNewsArticle(String id, NewsArticle updatedNewsArticle) {
        for (NewsArticle newsArticle : newsArticles) {
            if (newsArticle.getId().equals(id)) {
                newsArticles.set(newsArticles.indexOf(newsArticle), updatedNewsArticle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteNewsArticle(String id) {
        for (NewsArticle newsArticle : newsArticles) {
            if (newsArticle.getId().equals(id)) {
                newsArticles.remove(newsArticle);
                return true;
            }
        }
        return false;
    }

    /*
    *  1 = updated successfully
    * -1 = article was not found
    * -2 = article is already published
    *
    * */
    public int publishNewsArticle(String id) {
        for (NewsArticle newsArticle : newsArticles) {
            if (newsArticle.getId().equals(id)) {
                if (newsArticle.isPublished()) {
                    return -2;
                }
                newsArticle.setPublished(true);
                return 1;
            }
        }
        return -1;
    }

    public ArrayList<NewsArticle> getPublishedNewsArticles() {
        ArrayList<NewsArticle> result = new ArrayList<>();

        for (NewsArticle newsArticle : newsArticles) {
            if (newsArticle.isPublished()) {
                result.add(newsArticle);
            }
        }
        return result;
    }

    public ArrayList<NewsArticle> getPublishedNewsArticlesByCategory(String category) {
        ArrayList<NewsArticle> result = new ArrayList<>();

        for (NewsArticle newsArticle : newsArticles) {
            if (newsArticle.getCategory().equalsIgnoreCase(category)) {
                result.add(newsArticle);
            }
        }
        return result;

    }


}
