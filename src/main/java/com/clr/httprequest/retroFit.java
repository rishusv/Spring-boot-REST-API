package com.clr.httprequest;
import okhttp3.OkHttpClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Path;

import java.util.List;

// 1. Define API interface
interface UserService {
    @GET("/users/{user}/repos")
    Call<List<Repo>> listRepos(@Path("user") String user);
}

// 2. Repo model
class Repo {
    Long id;
    String name;
    String full_name;

    @Override
    public String toString() {
        return "Repo{id=" + id + ", name='" + name + "', fullName='" + full_name + "'}";
    }
}

@Component
public class retroFit implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Retrofit GitHub Demo ===");

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.github.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .client(new OkHttpClient())
                .build();

        UserService service = retrofit.create(UserService.class);

        Call<List<Repo>> repos = service.listRepos("octocat");

        List<Repo> repoList = repos.execute().body();
        repoList.forEach(System.out::println);
    }
}
