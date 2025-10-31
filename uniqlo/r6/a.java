package r6;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.InputStream;
import r6.o;

/* compiled from: AssetUriLoader.java */
/* loaded from: classes.dex */
public final class a<Data> implements o<Uri, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager f29038a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0402a<Data> f29039b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: r6.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0402a<Data> {
        l6.d<Data> a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<Uri, ParcelFileDescriptor>, InterfaceC0402a<ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final AssetManager f29040a;

        public b(AssetManager assetManager) {
            this.f29040a = assetManager;
        }

        @Override // r6.a.InterfaceC0402a
        public final l6.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new l6.h(assetManager, str);
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, ParcelFileDescriptor> b(s sVar) {
            return new a(this.f29040a, this);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class c implements p<Uri, InputStream>, InterfaceC0402a<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final AssetManager f29041a;

        public c(AssetManager assetManager) {
            this.f29041a = assetManager;
        }

        @Override // r6.a.InterfaceC0402a
        public final l6.d<InputStream> a(AssetManager assetManager, String str) {
            return new l6.n(assetManager, str);
        }

        @Override // r6.p
        @NonNull
        public final o<Uri, InputStream> b(s sVar) {
            return new a(this.f29041a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0402a<Data> interfaceC0402a) {
        this.f29038a = assetManager;
        this.f29039b = interfaceC0402a;
    }

    @Override // r6.o
    public final o.a a(@NonNull Uri uri, int i10, int i11, @NonNull k6.g gVar) {
        Uri uri2 = uri;
        return new o.a(new g7.d(uri2), this.f29039b.a(this.f29038a, uri2.toString().substring(22)));
    }

    @Override // r6.o
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (!"file".equals(uri2.getScheme()) || uri2.getPathSegments().isEmpty() || !"android_asset".equals(uri2.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }
}
