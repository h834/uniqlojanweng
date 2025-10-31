package r6;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.InputStream;
import r6.o;

/* compiled from: StringLoader.java */
/* loaded from: classes.dex */
public final class v<Data> implements o<String, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final o<Uri, Data> f29111a;

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements p<String, AssetFileDescriptor> {
        @Override // r6.p
        public final o<String, AssetFileDescriptor> b(@NonNull s sVar) {
            return new v(sVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<String, ParcelFileDescriptor> {
        @Override // r6.p
        @NonNull
        public final o<String, ParcelFileDescriptor> b(@NonNull s sVar) {
            return new v(sVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static class c implements p<String, InputStream> {
        @Override // r6.p
        @NonNull
        public final o<String, InputStream> b(@NonNull s sVar) {
            return new v(sVar.b(Uri.class, InputStream.class));
        }
    }

    public v(o<Uri, Data> oVar) {
        this.f29111a = oVar;
    }

    @Override // r6.o
    public final o.a a(@NonNull String str, int i10, int i11, @NonNull k6.g gVar) {
        Uri uri;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uri = null;
        } else if (str2.charAt(0) == '/') {
            uri = Uri.fromFile(new File(str2));
        } else {
            Uri parse = Uri.parse(str2);
            if (parse.getScheme() == null) {
                uri = Uri.fromFile(new File(str2));
            } else {
                uri = parse;
            }
        }
        if (uri == null) {
            return null;
        }
        o<Uri, Data> oVar = this.f29111a;
        if (!oVar.b(uri)) {
            return null;
        }
        return oVar.a(uri, i10, i11, gVar);
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull String str) {
        return true;
    }
}
