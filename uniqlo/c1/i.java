package c1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: BeginGetPublicKeyCredentialOption.kt */
/* loaded from: classes.dex */
public final class i extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Bundle candidateQueryData, @NotNull String id2, @NotNull String jsonString) {
        super(id2, "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", candidateQueryData);
        boolean z10;
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(jsonString, "requestJson");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        boolean z11 = true;
        boolean z12 = false;
        if (jsonString.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            try {
                new JSONObject(jsonString);
            } catch (Exception unused) {
                z11 = false;
            }
            z12 = z11;
        }
        if (z12) {
        } else {
            throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON".toString());
        }
    }
}
