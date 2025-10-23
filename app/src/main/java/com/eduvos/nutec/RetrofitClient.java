package com.eduvos.nutec;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // Use 10.0.2.2 to connect from the Android emulator to your local machine (localhost)
    // Use the HTTP port 5000 for simplicity in development.
    private static final String BASE_URL = "http://10.0.2.2:5000/api/";

    private static Retrofit retrofit = null;

    public static ApiService getApiService() {
        if (retrofit == null) {
            // Created a logging interceptor to see request and response logs
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

            // Created an OkHttpClient and add the interceptor
            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(loggingInterceptor)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client) // Set the custom client
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }

    //added to test connection
    public void pingServer(Context context) {
        ApiService apiService = RetrofitClient.getApiService();
        Log.d("API_TEST", "About to call ping endpoint");
        apiService.ping().enqueue(new Callback<PingResponse>() {
            @Override
            public void onResponse(Call<PingResponse> call, Response<PingResponse> response) {
                Log.d("API_TEST", "Response received! Code: " + response.code());
                if (response.isSuccessful() && response.body() != null) {
                    PingResponse ping = response.body();
                    Log.d("API", "API is working: " + ping.getMessage());
                    Toast.makeText(context,
                            "Connected! " + ping.getMessage(),
                            Toast.LENGTH_SHORT).show();
                } else {
                    Log.d("API_TEST", "SUCCESS (but maybe no body)!");
                }
            }

            @Override
            public void onFailure(Call<PingResponse> call, Throwable t) {
                Log.e("API", "Connection failed: " + t.getMessage());
                Log.e("API_TEST", "FAILED: " + t.getMessage());
                Toast.makeText(context,
                        "Failed: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
