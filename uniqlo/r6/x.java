package r6;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r6.o;

/* compiled from: UriLoader.java */
/* loaded from: classes.dex */
public final class x<Data> implements o<Uri, Data> {

    /* renamed from: b, reason: collision with root package name */
    public static final Set<String> f29115b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: a, reason: collision with root package name */
    public final c<Data> f29116a;

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f29117a;

        public a(ContentResolver contentResolver) {
            this.f29117a = contentResolver;
        }

        @Override // r6.x.c
        public final l6.d<AssetFileDescriptor> a(Uri uri) {
            return new l6.a(this.f29117a, uri);
        }

        @Override // r6.p
        public final o<Uri, AssetFileDescriptor> b(s sVar) {
            return new x(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f29118a;

        public b(ContentResolver contentResolver) {
            this.f29118a = contentResolver;
        }

        @Override // r6.x.c
        public final l6.d<ParcelFileDescriptor> a(Uri uri) {
            return new l6.i(this.f29118a, uri);
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, ParcelFileDescriptor> b(s sVar) {
            return new x(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public interface c<Data> {
        l6.d<Data> a(Uri uri);
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class d implements p<Uri, InputStream>, c<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f29119a;

        public d(ContentResolver contentResolver) {
            this.f29119a = contentResolver;
        }

        @Override // r6.x.c
        public final l6.d<InputStream> a(Uri uri) {
            return new l6.o(this.f29119a, uri);
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, InputStream> b(s sVar) {
            return new x(this);
        }
    }

    public x(c<Data> cVar) {
        this.f29116a = cVar;
    }

    @Override // r6.o
    public final o.a a(@NonNull Uri uri, int i10, int i11, @NonNull k6.g gVar) {
        Uri uri2 = uri;
        return new o.a(new g7.d(uri2), this.f29116a.a(uri2));
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        return f29115b.contains(uri.getScheme());
    }
}
