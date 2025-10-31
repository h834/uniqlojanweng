package l6;

import androidx.annotation.NonNull;

/* compiled from: DataFetcher.java */
/* loaded from: classes.dex */
public interface d<T> {

    /* compiled from: DataFetcher.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void d(@NonNull Exception exc);

        void f(T t7);
    }

    @NonNull
    Class<T> a();

    void b();

    void c(@NonNull com.bumptech.glide.h hVar, @NonNull a<? super T> aVar);

    void cancel();

    @NonNull
    k6.a e();
}
