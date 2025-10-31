package i7;

import androidx.annotation.NonNull;
import i7.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FactoryPools.java */
/* loaded from: classes.dex */
public final class b implements a.b<List<Object>> {
    @Override // i7.a.b
    @NonNull
    public final List<Object> create() {
        return new ArrayList();
    }
}
