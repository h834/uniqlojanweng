package w6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.List;
import k6.g;
import k6.i;
import n6.v;

/* compiled from: ResourceDrawableDecoder.java */
/* loaded from: classes.dex */
public final class e implements i<Uri, Drawable> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f34063a;

    public e(Context context) {
        this.f34063a = context.getApplicationContext();
    }

    @Override // k6.i
    public final boolean a(@NonNull Uri uri, @NonNull g gVar) {
        return uri.getScheme().equals("android.resource");
    }

    @Override // k6.i
    public final /* bridge */ /* synthetic */ v<Drawable> b(@NonNull Uri uri, int i10, int i11, @NonNull g gVar) {
        return c(uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v c(@NonNull Uri uri) {
        Context createPackageContext;
        List<String> pathSegments;
        int parseInt;
        Drawable a10;
        String authority = uri.getAuthority();
        Context context = this.f34063a;
        if (!authority.equals(context.getPackageName())) {
            try {
                createPackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e10) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException(androidx.activity.b.d("Failed to obtain context or unrecognized Uri format for: ", uri), e10);
                }
            }
            pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                List<String> pathSegments2 = uri.getPathSegments();
                String authority2 = uri.getAuthority();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                parseInt = createPackageContext.getResources().getIdentifier(str2, str, authority2);
                if (parseInt == 0) {
                    parseInt = Resources.getSystem().getIdentifier(str2, str, "android");
                }
                if (parseInt == 0) {
                    throw new IllegalArgumentException(androidx.activity.b.d("Failed to find resource id for: ", uri));
                }
            } else if (pathSegments.size() == 1) {
                try {
                    parseInt = Integer.parseInt(uri.getPathSegments().get(0));
                } catch (NumberFormatException e11) {
                    throw new IllegalArgumentException(androidx.activity.b.d("Unrecognized Uri format: ", uri), e11);
                }
            } else {
                throw new IllegalArgumentException(androidx.activity.b.d("Unrecognized Uri format: ", uri));
            }
            a10 = a.a(context, createPackageContext, parseInt, null);
            if (a10 != null) {
                return null;
            }
            return new d(a10);
        }
        createPackageContext = context;
        pathSegments = uri.getPathSegments();
        if (pathSegments.size() != 2) {
        }
        a10 = a.a(context, createPackageContext, parseInt, null);
        if (a10 != null) {
        }
    }
}
