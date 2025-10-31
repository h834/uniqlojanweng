package com.fastretailing.design;

import a2.p;
import android.util.SparseIntArray;
import android.view.View;
import c9.b;
import com.uniqlo.sg.catalogue.R;
import h1.e;
import h1.f;
import h1.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class DataBinderMapperImpl extends e {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f8172a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final HashMap<String, Integer> f8173a;

        static {
            HashMap<String, Integer> hashMap = new HashMap<>(1);
            f8173a = hashMap;
            hashMap.put("layout/dialog_general_fragment_0", Integer.valueOf(R.layout.dialog_general_fragment));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        f8172a = sparseIntArray;
        sparseIntArray.put(R.layout.dialog_general_fragment, 1);
    }

    @Override // h1.e
    public final List<e> a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // h1.e
    public final v b(f fVar, View view, int i10) {
        int i11 = f8172a.get(i10);
        if (i11 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                if (i11 == 1) {
                    if ("layout/dialog_general_fragment_0".equals(tag)) {
                        return new b(view, fVar);
                    }
                    throw new IllegalArgumentException(p.i("The tag for dialog_general_fragment is invalid. Received: ", tag));
                }
                return null;
            }
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h1.e
    public final v c(f fVar, View[] viewArr, int i10) {
        if (viewArr.length != 0 && f8172a.get(i10) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h1.e
    public final int d(String str) {
        Integer num;
        if (str == null || (num = a.f8173a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
