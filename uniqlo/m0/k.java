package m0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import l0.d;
import s0.m;

/* compiled from: TypefaceCompatBaseImpl.java */
/* loaded from: classes.dex */
public class k {

    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        int a(T t7);

        boolean b(T t7);
    }

    public k() {
        new ConcurrentHashMap();
    }

    public static <T> T d(T[] tArr, int i10, a<T> aVar) {
        int i11;
        boolean z10;
        int i12;
        if ((i10 & 1) == 0) {
            i11 = 400;
        } else {
            i11 = 700;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        T t7 = null;
        int i13 = a.e.API_PRIORITY_OTHER;
        for (T t10 : tArr) {
            int abs = Math.abs(aVar.a(t10) - i11) * 2;
            if (aVar.b(t10) == z10) {
                i12 = 0;
            } else {
                i12 = 1;
            }
            int i14 = abs + i12;
            if (t7 == null || i13 > i14) {
                t7 = t10;
                i13 = i14;
            }
        }
        return t7;
    }

    public Typeface a(Context context, d.c cVar, Resources resources, int i10) {
        throw null;
    }

    public Typeface b(Context context, @NonNull m[] mVarArr, int i10) {
        throw null;
    }

    public Typeface c(Context context, Resources resources, int i10, String str, int i11) {
        File d5 = l.d(context);
        if (d5 == null) {
            return null;
        }
        try {
            if (!l.b(d5, resources, i10)) {
                return null;
            }
            return Typeface.createFromFile(d5.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            d5.delete();
        }
    }

    public m e(int i10, m[] mVarArr) {
        return (m) d(mVarArr, i10, new j());
    }
}
