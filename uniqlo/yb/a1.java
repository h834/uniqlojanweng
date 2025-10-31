package yb;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f36753a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f36754b;

    /* renamed from: c, reason: collision with root package name */
    public final long f36755c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Bundle f36756d;

    public a1(@NonNull String str, @NonNull String str2, Bundle bundle, long j10) {
        this.f36753a = str;
        this.f36754b = str2;
        this.f36756d = bundle;
        this.f36755c = j10;
    }

    public static a1 b(z zVar) {
        return new a1(zVar.f37456a, zVar.f37458c, zVar.f37457b.Y(), zVar.f37459d);
    }

    public final z a() {
        return new z(this.f36753a, new y(new Bundle(this.f36756d)), this.f36754b, this.f36755c);
    }

    public final String toString() {
        return "origin=" + this.f36754b + ",name=" + this.f36753a + ",params=" + String.valueOf(this.f36756d);
    }
}
