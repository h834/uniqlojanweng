package m6;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import l6.d;
import l6.g;

/* compiled from: ThumbFetcher.java */
/* loaded from: classes.dex */
public final class a implements d<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f23119a;

    /* renamed from: b, reason: collision with root package name */
    public final c f23120b;

    /* renamed from: c, reason: collision with root package name */
    public InputStream f23121c;

    /* compiled from: ThumbFetcher.java */
    /* renamed from: m6.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0308a implements m6.b {

        /* renamed from: b, reason: collision with root package name */
        public static final String[] f23122b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f23123a;

        public C0308a(ContentResolver contentResolver) {
            this.f23123a = contentResolver;
        }

        @Override // m6.b
        public final Cursor a(Uri uri) {
            return this.f23123a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f23122b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes.dex */
    public static class b implements m6.b {

        /* renamed from: b, reason: collision with root package name */
        public static final String[] f23124b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f23125a;

        public b(ContentResolver contentResolver) {
            this.f23125a = contentResolver;
        }

        @Override // m6.b
        public final Cursor a(Uri uri) {
            return this.f23125a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f23124b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public a(Uri uri, c cVar) {
        this.f23119a = uri;
        this.f23120b = cVar;
    }

    public static a d(Context context, Uri uri, m6.b bVar) {
        return new a(uri, new c(com.bumptech.glide.c.b(context).f7867d.d(), bVar, com.bumptech.glide.c.b(context).f7868e, context.getContentResolver()));
    }

    @Override // l6.d
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // l6.d
    public final void b() {
        InputStream inputStream = this.f23121c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // l6.d
    public final void c(@NonNull h hVar, @NonNull d.a<? super InputStream> aVar) {
        try {
            InputStream f10 = f();
            this.f23121c = f10;
            aVar.f(f10);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e10);
            }
            aVar.d(e10);
        }
    }

    @Override // l6.d
    @NonNull
    public final k6.a e() {
        return k6.a.LOCAL;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0046, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
    
        if (r7 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0044, code lost:
    
        if (r7 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0049, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e3  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, java.lang.NullPointerException] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputStream f() {
        SecurityException e10;
        Cursor cursor;
        InputStream inputStream;
        int i10;
        Uri uri = this.f23119a;
        c cVar = this.f23120b;
        cVar.getClass();
        ?? r52 = 0;
        InputStream inputStream2 = null;
        boolean z10 = false;
        try {
            cursor = cVar.f23126a.a(uri);
        } catch (SecurityException e11) {
            e10 = e11;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (r52 != 0) {
            }
            throw th;
        }
        if (cursor != null) {
            try {
                try {
                } catch (SecurityException e12) {
                    e10 = e12;
                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                        Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e10);
                    }
                }
                if (cursor.moveToFirst()) {
                    String str = cursor.getString(0);
                    cursor.close();
                    boolean isEmpty = TextUtils.isEmpty(str);
                    ContentResolver contentResolver = cVar.f23128c;
                    if (!isEmpty) {
                        File file = new File(str);
                        if (file.exists() && 0 < file.length()) {
                            z10 = true;
                        }
                        if (z10) {
                            Uri fromFile = Uri.fromFile(file);
                            try {
                                inputStream = contentResolver.openInputStream(fromFile);
                                if (inputStream != null) {
                                    try {
                                        try {
                                            inputStream2 = contentResolver.openInputStream(uri);
                                            i10 = com.bumptech.glide.load.a.a(cVar.f23127b, inputStream2, cVar.f23129d);
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (IOException unused) {
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            if (0 != 0) {
                                                try {
                                                    r52.close();
                                                } catch (IOException unused2) {
                                                }
                                            }
                                            throw th3;
                                        }
                                    } catch (IOException | NullPointerException e13) {
                                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                            Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e13);
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                    }
                                    if (i10 != -1) {
                                        return new g(inputStream, i10);
                                    }
                                    return inputStream;
                                }
                                i10 = -1;
                                if (i10 != -1) {
                                }
                            } catch (NullPointerException e14) {
                                throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e14));
                            }
                        }
                    }
                    inputStream = null;
                    if (inputStream != null) {
                    }
                    i10 = -1;
                    if (i10 != -1) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                r52 = cursor;
                if (r52 != 0) {
                    r52.close();
                }
                throw th;
            }
        }
    }

    @Override // l6.d
    public final void cancel() {
    }
}
