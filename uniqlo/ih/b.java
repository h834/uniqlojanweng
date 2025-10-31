package ih;

import android.os.Trace;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import re.d;
import re.e;
import re.r;

/* compiled from: ComponentMonitor.java */
/* loaded from: classes2.dex */
public final class b implements e {
    @Override // re.e
    public final List<re.a<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final re.a<?> aVar : componentRegistrar.getComponents()) {
            final String str = aVar.f29613a;
            if (str != null) {
                aVar = new re.a<>(str, aVar.f29614b, aVar.f29615c, aVar.f29616d, aVar.f29617e, new d() { // from class: ih.a
                    @Override // re.d
                    public final Object g(r rVar) {
                        String str2 = str;
                        re.a aVar2 = aVar;
                        try {
                            Trace.beginSection(str2);
                            return aVar2.f29618f.g(rVar);
                        } finally {
                            Trace.endSection();
                        }
                    }
                }, aVar.f29619g);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }
}
