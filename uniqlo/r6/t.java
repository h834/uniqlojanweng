package r6;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.InputStream;
import r6.o;

/* compiled from: ResourceLoader.java */
/* loaded from: classes.dex */
public final class t<Data> implements o<Integer, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final o<Uri, Data> f29104a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f29105b;

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f29106a;

        public a(Resources resources) {
            this.f29106a = resources;
        }

        @Override // r6.p
        public final o<Integer, AssetFileDescriptor> b(s sVar) {
            return new t(this.f29106a, sVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<Integer, ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f29107a;

        public b(Resources resources) {
            this.f29107a = resources;
        }

        @Override // r6.p
        @NonNull
        public final o<Integer, ParcelFileDescriptor> b(s sVar) {
            return new t(this.f29107a, sVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class c implements p<Integer, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f29108a;

        public c(Resources resources) {
            this.f29108a = resources;
        }

        @Override // r6.p
        @NonNull
        public final o<Integer, InputStream> b(s sVar) {
            return new t(this.f29108a, sVar.b(Uri.class, InputStream.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class d implements p<Integer, Uri> {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f29109a;

        public d(Resources resources) {
            this.f29109a = resources;
        }

        @Override // r6.p
        @NonNull
        public final o<Integer, Uri> b(s sVar) {
            return new t(this.f29109a, w.f29112a);
        }
    }

    public t(Resources resources, o<Uri, Data> oVar) {
        this.f29105b = resources;
        this.f29104a = oVar;
    }

    @Override // r6.o
    public final o.a a(@NonNull Integer num, int i10, int i11, @NonNull k6.g gVar) {
        Uri uri;
        Integer num2 = num;
        Resources resources = this.f29105b;
        try {
            uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e10);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f29104a.a(uri, i10, i11, gVar);
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull Integer num) {
        return true;
    }
}
