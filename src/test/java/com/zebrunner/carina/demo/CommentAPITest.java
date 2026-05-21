package com.zebrunner.carina.demo;

import com.zebrunner.carina.api.apitools.validation.JsonCompareKeywords;
import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.demo.api.comments.*;
import org.skyscreamer.jsonassert.JSONCompareMode;
import org.testng.annotations.Test;


public class CommentAPITest implements IAbstractTest {

    @Test
    @MethodOwner(owner = "ovishenkova")
    public void testGetComment() {
        GetCommentMethod get = new GetCommentMethod(1L);
        get.callAPIExpectSuccess();
        get.validateResponse(JSONCompareMode.NON_EXTENSIBLE,
                JsonCompareKeywords.ARRAY_CONTAINS.getKey());
    }

    @Test
    @MethodOwner(owner = "ovishenkova")
    public void testCreateComment() {
        PostCommentMethod post = new PostCommentMethod();
        post.callAPIExpectSuccess();
        post.validateResponse(JSONCompareMode.NON_EXTENSIBLE,
                JsonCompareKeywords.ARRAY_CONTAINS.getKey());

    }

    @Test
    @MethodOwner(owner = "ovishenkova")
    public void testCreateComment2() {
        PostComment2Method post2 = new PostComment2Method();
        post2.callAPIExpectSuccess();
    }

    @Test
    @MethodOwner(owner = "ovishenkova")
    public void testUpdateComment() {
        PutCommentMethod put = new PutCommentMethod(1L);
        put.callAPIExpectSuccess();
        put.validateResponse(JSONCompareMode.NON_EXTENSIBLE,
                JsonCompareKeywords.ARRAY_CONTAINS.getKey());

    }

    @Test
    @MethodOwner(owner = "ovishenkova")
    public void testDeleteComment() {
        DeleteCommentMethod delete = new DeleteCommentMethod(1L);
        delete.callAPIExpectSuccess();
    }
}

