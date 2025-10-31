package l6;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import l6.d;

/* compiled from: LocalUriFetcher.java */
/* loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f22217a;

    /* renamed from: b, reason: collision with root package name */
    public final ContentResolver f22218b;

    /* renamed from: c, reason: collision with root package name */
    public T f22219c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f22218b = contentResolver;
        this.f22217a = uri;
    }

    @Override // l6.d
    public final void b() {
        T t7 = this.f22219c;
        if (t7 != null) {
            try {
                d(t7);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
    @Override // l6.d
    public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super T> aVar) {
        try {
            ?? r32 = (T) f(this.f22218b, this.f22217a);
            this.f22219c = r32;
            aVar.f(r32);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e10);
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

    public abstract Object f(ContentResolver contentResolver, Uri uri);

    @Override // l6.d
    public final void cancel() {
    }
}
