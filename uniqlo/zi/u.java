package zi;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* compiled from: QueueUrlHelper.java */
/* loaded from: classes2.dex */
public abstract class u {
    public static Uri a(Uri uri, String str) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        if (!encodedQuery.contains("userId=")) {
            encodedQuery = a0.a.l("userId=", str, "&", encodedQuery);
        }
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.i(uri.getScheme());
        builder.e(uri.getHost());
        String encodedPath = uri.getPath();
        Intrinsics.checkNotNullParameter(encodedPath, "encodedPath");
        if (kotlin.text.n.p(encodedPath, "/")) {
            builder.h(0, encodedPath.length(), encodedPath);
            builder.d(encodedQuery);
            return Uri.parse(builder.c().h().toString());
        }
        throw new IllegalArgumentException(Intrinsics.i(encodedPath, "unexpected encodedPath: ").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r4.contains("&" + r5) != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(Uri uri, String str) {
        boolean z10 = false;
        if (uri == null) {
            return false;
        }
        String query = uri.getQuery();
        if (query == null) {
            query = "";
        }
        String format = String.format("userId=%s", str);
        if (!query.startsWith(format)) {
        }
        z10 = true;
        return !z10;
    }
}
