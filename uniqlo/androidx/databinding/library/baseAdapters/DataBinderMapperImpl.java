package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import h1.e;
import h1.f;
import h1.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class DataBinderMapperImpl extends e {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f3065a = new SparseIntArray(0);

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final HashMap<String, Integer> f3066a = new HashMap<>(0);
    }

    @Override // h1.e
    public final List<e> a() {
        return new ArrayList(0);
    }

    @Override // h1.e
    public final v b(f fVar, View view, int i10) {
        if (f3065a.get(i10) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h1.e
    public final v c(f fVar, View[] viewArr, int i10) {
        if (viewArr.length != 0 && f3065a.get(i10) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h1.e
    public final int d(String str) {
        Integer num;
        if (str == null || (num = a.f3066a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
