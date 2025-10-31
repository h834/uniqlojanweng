package r6;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileNotFoundException;
import l6.d;
import r6.o;

/* compiled from: MediaStoreFileLoader.java */
/* loaded from: classes.dex */
public final class k implements o<Uri, File> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f29069a;

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Uri, File> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f29070a;

        public a(Context context) {
            this.f29070a = context;
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, File> b(s sVar) {
            return new k(this.f29070a);
        }
    }

    public k(Context context) {
        this.f29069a = context;
    }

    @Override // r6.o
    public final o.a<File> a(@NonNull Uri uri, int i10, int i11, @NonNull k6.g gVar) {
        Uri uri2 = uri;
        return new o.a<>(new g7.d(uri2), new b(this.f29069a, uri2));
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        return nd.d.g(uri);
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static class b implements l6.d<File> {

        /* renamed from: c, reason: collision with root package name */
        public static final String[] f29071c = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        public final Context f29072a;

        /* renamed from: b, reason: collision with root package name */
        public final Uri f29073b;

        public b(Context context, Uri uri) {
            this.f29072a = context;
            this.f29073b = uri;
        }

        @Override // l6.d
        @NonNull
        public final Class<File> a() {
            return File.class;
        }

        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super File> aVar) {
            Cursor query = this.f29072a.getContentResolver().query(this.f29073b, f29071c, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                aVar.d(new FileNotFoundException("Failed to find file path for: " + this.f29073b));
                return;
            }
            aVar.f(new File(str));
        }

        @Override // l6.d
        @NonNull
        public final k6.a e() {
            return k6.a.LOCAL;
        }

        @Override // l6.d
        public final void b() {
        }

        @Override // l6.d
        public final void cancel() {
        }
    }
}
