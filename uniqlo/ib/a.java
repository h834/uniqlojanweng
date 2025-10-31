package ib;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.j;
import java.util.Locale;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f16976a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16977b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16978c;

    public a(@NonNull String str, @NonNull String... strArr) {
        String sb2;
        if (strArr.length == 0) {
            sb2 = "";
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('[');
            for (String str2 : strArr) {
                if (sb3.length() > 1) {
                    sb3.append(",");
                }
                sb3.append(str2);
            }
            sb3.append("] ");
            sb2 = sb3.toString();
        }
        this.f16977b = sb2;
        this.f16976a = str;
        new j(str, null);
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f16976a, i10)) {
            i10++;
        }
        this.f16978c = i10;
    }

    public final void a(@NonNull String str, @NonNull Object... objArr) {
        boolean z10;
        if (this.f16978c <= 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Log.d(this.f16976a, d(str, objArr));
        }
    }

    public final void b(@NonNull Exception exc, @NonNull String str, @NonNull Object... objArr) {
        Log.e(this.f16976a, d(str, objArr), exc);
    }

    public final void c(@NonNull String str, @NonNull Object... objArr) {
        Log.e(this.f16976a, d(str, objArr));
    }

    @NonNull
    public final String d(@NonNull String str, @NonNull Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f16977b.concat(str);
    }

    public final void e(@NonNull String str, @NonNull Object... objArr) {
        boolean z10;
        if (this.f16978c <= 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Log.v(this.f16976a, d(str, objArr));
        }
    }

    public final void f(@NonNull String str, @NonNull Object... objArr) {
        Log.w(this.f16976a, d(str, objArr));
    }
}
