package s6;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import k6.g;
import l6.d;
import r6.o;
import r6.p;
import r6.s;

/* compiled from: QMediaStoreUriLoader.java */
/* loaded from: classes.dex */
public final class e<DataT> implements o<Uri, DataT> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f30479a;

    /* renamed from: b, reason: collision with root package name */
    public final o<File, DataT> f30480b;

    /* renamed from: c, reason: collision with root package name */
    public final o<Uri, DataT> f30481c;

    /* renamed from: d, reason: collision with root package name */
    public final Class<DataT> f30482d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static abstract class a<DataT> implements p<Uri, DataT> {

        /* renamed from: a, reason: collision with root package name */
        public final Context f30483a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<DataT> f30484b;

        public a(Context context, Class<DataT> cls) {
            this.f30483a = context;
            this.f30484b = cls;
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, DataT> b(@NonNull s sVar) {
            Class<DataT> cls = this.f30484b;
            return new e(this.f30483a, sVar.b(File.class, cls), sVar.b(Uri.class, cls), cls);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static final class d<DataT> implements l6.d<DataT> {

        /* renamed from: s, reason: collision with root package name */
        public static final String[] f30485s = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        public final Context f30486a;

        /* renamed from: b, reason: collision with root package name */
        public final o<File, DataT> f30487b;

        /* renamed from: c, reason: collision with root package name */
        public final o<Uri, DataT> f30488c;

        /* renamed from: d, reason: collision with root package name */
        public final Uri f30489d;

        /* renamed from: e, reason: collision with root package name */
        public final int f30490e;

        /* renamed from: f, reason: collision with root package name */
        public final int f30491f;

        /* renamed from: i, reason: collision with root package name */
        public final g f30492i;

        /* renamed from: p, reason: collision with root package name */
        public final Class<DataT> f30493p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f30494q;

        /* renamed from: r, reason: collision with root package name */
        public volatile l6.d<DataT> f30495r;

        public d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Uri uri, int i10, int i11, g gVar, Class<DataT> cls) {
            this.f30486a = context.getApplicationContext();
            this.f30487b = oVar;
            this.f30488c = oVar2;
            this.f30489d = uri;
            this.f30490e = i10;
            this.f30491f = i11;
            this.f30492i = gVar;
            this.f30493p = cls;
        }

        @Override // l6.d
        @NonNull
        public final Class<DataT> a() {
            return this.f30493p;
        }

        @Override // l6.d
        public final void b() {
            l6.d<DataT> dVar = this.f30495r;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // l6.d
        public final void c(@NonNull h hVar, @NonNull d.a<? super DataT> aVar) {
            try {
                l6.d<DataT> d5 = d();
                if (d5 == null) {
                    aVar.d(new IllegalArgumentException("Failed to build fetcher for: " + this.f30489d));
                } else {
                    this.f30495r = d5;
                    if (this.f30494q) {
                        cancel();
                    } else {
                        d5.c(hVar, aVar);
                    }
                }
            } catch (FileNotFoundException e10) {
                aVar.d(e10);
            }
        }

        @Override // l6.d
        public final void cancel() {
            this.f30494q = true;
            l6.d<DataT> dVar = this.f30495r;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        public final l6.d<DataT> d() {
            boolean isExternalStorageLegacy;
            boolean z10;
            o.a<DataT> a10;
            isExternalStorageLegacy = Environment.isExternalStorageLegacy();
            Cursor cursor = null;
            g gVar = this.f30492i;
            int i10 = this.f30491f;
            int i11 = this.f30490e;
            Context context = this.f30486a;
            if (isExternalStorageLegacy) {
                Uri uri = this.f30489d;
                try {
                    Cursor query = context.getContentResolver().query(uri, f30485s, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                                if (!TextUtils.isEmpty(string)) {
                                    File file = new File(string);
                                    query.close();
                                    a10 = this.f30487b.a(file, i11, i10, gVar);
                                } else {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Uri uri2 = this.f30489d;
                if (z10) {
                    uri2 = MediaStore.setRequireOriginal(uri2);
                }
                a10 = this.f30488c.a(uri2, i11, i10, gVar);
            }
            if (a10 == null) {
                return null;
            }
            return a10.f29081c;
        }

        @Override // l6.d
        @NonNull
        public final k6.a e() {
            return k6.a.LOCAL;
        }
    }

    public e(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Class<DataT> cls) {
        this.f30479a = context.getApplicationContext();
        this.f30480b = oVar;
        this.f30481c = oVar2;
        this.f30482d = cls;
    }

    @Override // r6.o
    public final o.a a(@NonNull Uri uri, int i10, int i11, @NonNull g gVar) {
        Uri uri2 = uri;
        return new o.a(new g7.d(uri2), new d(this.f30479a, this.f30480b, this.f30481c, uri2, i10, i11, gVar, this.f30482d));
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (Build.VERSION.SDK_INT >= 29 && nd.d.g(uri2)) {
            return true;
        }
        return false;
    }
}
