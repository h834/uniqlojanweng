package c1;

import android.os.Bundle;
import androidx.credentials.internal.FrameworkClassParsingException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: BeginCreatePublicKeyCredentialRequest.kt */
/* loaded from: classes.dex */
public final class d extends c1.a {

    /* compiled from: BeginCreatePublicKeyCredentialRequest.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static d a(@NotNull Bundle data) {
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                String string = data.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                data.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                Intrinsics.c(string);
                return new d(string, data);
            } catch (Exception unused) {
                throw new FrameworkClassParsingException();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String jsonString, @NotNull Bundle candidateQueryData) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", candidateQueryData);
        boolean z10;
        Intrinsics.checkNotNullParameter(jsonString, "requestJson");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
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
            candidateQueryData.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", jsonString);
            return;
        }
        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON".toString());
    }
}
