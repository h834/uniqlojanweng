package nr;

import java.util.ArrayList;
import java.util.List;
import yq.j;
import yq.l;

/* compiled from: ArrayListSupplier.java */
/* loaded from: classes2.dex */
public enum b implements l<List<Object>>, j<Object, List<Object>> {
    INSTANCE;

    public static <T, O> j<O, List<T>> asFunction() {
        return INSTANCE;
    }

    public static <T> l<List<T>> asSupplier() {
        return INSTANCE;
    }

    @Override // yq.j
    public List<Object> apply(Object obj) {
        return new ArrayList();
    }

    @Override // yq.l
    public List<Object> get() {
        return new ArrayList();
    }
}
