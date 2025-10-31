package n6;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.GlideException;
import i7.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n6.j;

/* compiled from: LoadPath.java */
/* loaded from: classes.dex */
public final class t<Data, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    public final u0.d<List<Throwable>> f24250a;

    /* renamed from: b, reason: collision with root package name */
    public final List<? extends k<Data, ResourceType, Transcode>> f24251b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24252c;

    public t(Class cls, Class cls2, Class cls3, List list, a.c cVar) {
        this.f24250a = cVar;
        if (!list.isEmpty()) {
            this.f24251b = list;
            this.f24252c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final v a(int i10, int i11, @NonNull k6.g gVar, l6.e eVar, j.c cVar) {
        u0.d<List<Throwable>> dVar = this.f24250a;
        List<Throwable> b9 = dVar.b();
        h7.j.b(b9);
        List<Throwable> list = b9;
        try {
            List<? extends k<Data, ResourceType, Transcode>> list2 = this.f24251b;
            int size = list2.size();
            v vVar = null;
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    vVar = list2.get(i12).a(i10, i11, gVar, eVar, cVar);
                } catch (GlideException e10) {
                    list.add(e10);
                }
                if (vVar != null) {
                    break;
                }
            }
            if (vVar != null) {
                return vVar;
            }
            throw new GlideException(this.f24252c, new ArrayList(list));
        } finally {
            dVar.a(list);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f24251b.toArray()) + '}';
    }
}
