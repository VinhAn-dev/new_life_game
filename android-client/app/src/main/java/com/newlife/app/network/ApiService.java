package com.newlife.app.network;

import com.newlife.app.network.model.CharacterResponse;
import com.newlife.app.network.model.ChooseRequest;
import com.newlife.app.network.model.ChooseResponse;
import com.newlife.app.network.model.CreateCharacterRequest;
import com.newlife.app.network.model.NextYearResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    @POST("api/mvp/character/new")
    Call<CharacterResponse> createCharacter(@Body CreateCharacterRequest request);

    @POST("api/mvp/character/{id}/next-year")
    Call<NextYearResponse> nextYear(@Path("id") long characterId);

    @POST("api/mvp/character/{id}/choose")
    Call<ChooseResponse> choose(@Path("id") long characterId, @Body ChooseRequest request);
}
