package l6;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import l6.d;

/* compiled from: AssetPathFetcher.java */
/* loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    public final String f22196a;

    /* renamed from: b, reason: collision with root package name */
    public final AssetManager f22197b;

    /* renamed from: c, reason: collision with root package name */
    public T f22198c;

    public b(AssetManager assetManager, String str) {
        this.f22197b = assetManager;
        this.f22196a = str;
    }

    @Override // l6.d
    public final void b() {
        T t7 = this.f22198c;
        if (t7 == null) {
            return;
        }
        try {
            d(t7);
        } catch (IOException unused) {
        }
    }

    @Override // l6.d
    public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super T> aVar) {
        try {
            T f10 = f(this.f22197b, this.f22196a);
            this.f22198c = f10;
            aVar.f(f10);
        } catch (IOException e10) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e10);
            }
            aVar.d(e10);
        }
    }

    public abstract void d(T t7);

    @Override // l6.d
    @NonNull
    public final k6.a e() {
        return k6.a.LOCAL;
    }

    public abstract T f(AssetManager assetManager, String str);

    @Override // l6.d
    public final void cancel() {
    }
}
