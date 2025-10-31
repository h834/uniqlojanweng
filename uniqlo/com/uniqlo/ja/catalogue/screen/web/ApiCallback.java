package com.uniqlo.ja.catalogue.screen.web;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xm.g;

/* compiled from: JsCallback.kt */
@Keep
@Metadata
/* loaded from: classes2.dex */
public final class ApiCallback extends g {

    @NotNull
    private final String apiName;

    @NotNull
    private final Map<String, Object> result;

    @NotNull
    private final String session;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCallback(@NotNull String session, @NotNull String apiName, @NotNull Map<String, ? extends Object> result) {
        super(null);
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(result, "result");
        this.session = session;
        this.apiName = apiName;
        this.result = result;
    }

    @NotNull
    public final String getApiName() {
        return this.apiName;
    }

    @NotNull
    public final Map<String, Object> getResult() {
        return this.result;
    }

    @NotNull
    public final String getSession() {
        return this.session;
    }
}
