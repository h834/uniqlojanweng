package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class w implements a.d {

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public static final w f8800b = new w(new a().f8802a);

    /* renamed from: a, reason: collision with root package name */
    public final String f8801a;

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public String f8802a;
    }

    public /* synthetic */ w(String str) {
        this.f8801a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        return p.a(this.f8801a, ((w) obj).f8801a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8801a});
    }
}
