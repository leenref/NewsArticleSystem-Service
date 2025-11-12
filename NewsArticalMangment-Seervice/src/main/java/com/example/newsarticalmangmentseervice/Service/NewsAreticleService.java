package com.example.newsarticalmangmentseervice.Service;

import com.example.newsarticalmangmentseervice.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsAreticleService {
    ArrayList<NewsArticle> newsArticles=new ArrayList<>();


    public ArrayList<NewsArticle> getNewsArticles(){
        return newsArticles;
    }

    public void addNews(NewsArticle newsArticle){
        newsArticles.add(newsArticle);
    }

    public boolean updateNews(String id, NewsArticle newsArticle){
        for(int i=0; i< newsArticles.size();i++){
            if(newsArticles.get(i).getId().equals(id)){
                newsArticles.set(i,newsArticle);
                return true;
            }
        }
        return false;
    }
    public boolean deleteNews(String id){
        for(int i=0;i< newsArticles.size();i++){
            if (newsArticles.get(i).getId().equals(id)){
                newsArticles.remove(i);
                return true;
            }
        }
        return false;

    }

    public boolean publishNews(String id){
        for(NewsArticle n: newsArticles){
            if(n.getId().equals(id)){
                n.setPublished(true);
                n.setPublishDate(LocalDate.now());
                return true;
            }
        }
        return false;
    }

    public ArrayList<NewsArticle> getPublishedArticles() {
        ArrayList<NewsArticle> published = new ArrayList<>();
        for (NewsArticle a : newsArticles) {
            if (a.isPublished()) {
                published.add(a);
            }
        }
        return published;
    }

    public ArrayList<NewsArticle> getArticlesByCategory(String category){
        ArrayList<NewsArticle> newsCategory=new ArrayList<>();
        for(NewsArticle n: newsArticles){
            if(n.getCategory().equals(category)){
                newsCategory.add(n);
            }
        }
        return newsCategory;
    }


}

