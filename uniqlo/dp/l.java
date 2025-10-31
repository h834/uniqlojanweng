package dp;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntentUri.kt */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f12227a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12228b;

    public l(Intent intent, String str) {
        this.f12227a = intent;
        this.f12228b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Intrinsics.a(this.f12227a, lVar.f12227a) && Intrinsics.a(this.f12228b, lVar.f12228b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        Intent intent = this.f12227a;
        if (intent == null) {
            hashCode = 0;
        } else {
            hashCode = intent.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f12228b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "IntentUri(intent=" + this.f12227a + ", fallbackUrl=" + this.f12228b + ")";
    }
}
