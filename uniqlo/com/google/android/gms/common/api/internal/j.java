package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class j<L> {

    /* renamed from: a, reason: collision with root package name */
    public final nb.a f8573a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f8574b;

    /* renamed from: c, reason: collision with root package name */
    public volatile a f8575c;

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static final class a<L> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f8576a;

        /* renamed from: b, reason: collision with root package name */
        public final String f8577b;

        public a(L l10, String str) {
            this.f8576a = l10;
            this.f8577b = str;
        }

        @NonNull
        public final String a() {
            return this.f8577b + "@" + System.identityHashCode(this.f8576a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f8576a == aVar.f8576a && this.f8577b.equals(aVar.f8577b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8577b.hashCode() + (System.identityHashCode(this.f8576a) * 31);
        }
    }

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public interface b<L> {
        void notifyListener(@NonNull L l10);

        void onNotifyListenerFailed();
    }

    public j(@NonNull Looper looper, @NonNull L l10, @NonNull String str) {
        this.f8573a = new nb.a(looper);
        if (l10 != null) {
            this.f8574b = l10;
            com.google.android.gms.common.internal.r.f(str);
            this.f8575c = new a(l10, str);
            return;
        }
        throw new NullPointerException("Listener must not be null");
    }

    public final void a(@NonNull b<? super L> bVar) {
        this.f8573a.execute(new eb.n(2, this, bVar));
    }
}
