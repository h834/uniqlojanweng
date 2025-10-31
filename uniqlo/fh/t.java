package fh;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionDataStoreConfigs.kt */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f13948a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f13949b;

    static {
        String b9 = s.b();
        Intrinsics.checkNotNullParameter(b9, "<this>");
        byte[] bytes = b9.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String encodeToString = Base64.encodeToString(bytes, 10);
        f13948a = a0.f.i("firebase_session_", encodeToString, "_data");
        f13949b = a0.f.i("firebase_session_", encodeToString, "_settings");
    }
}
