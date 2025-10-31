package n6;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.GlideException;
import i7.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import n6.j;
import r6.o;

/* compiled from: DecodePath.java */
/* loaded from: classes.dex */
public final class k<DataType, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    public final Class<DataType> f24176a;

    /* renamed from: b, reason: collision with root package name */
    public final List<? extends k6.i<DataType, ResourceType>> f24177b;

    /* renamed from: c, reason: collision with root package name */
    public final z6.e<ResourceType, Transcode> f24178c;

    /* renamed from: d, reason: collision with root package name */
    public final u0.d<List<Throwable>> f24179d;

    /* renamed from: e, reason: collision with root package name */
    public final String f24180e;

    public k(Class cls, Class cls2, Class cls3, List list, z6.e eVar, a.c cVar) {
        this.f24176a = cls;
        this.f24177b = list;
        this.f24178c = eVar;
        this.f24179d = cVar;
        this.f24180e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final v a(int i10, int i11, @NonNull k6.g gVar, l6.e eVar, j.c cVar) {
        v vVar;
        k6.k kVar;
        boolean z10;
        k6.c cVar2;
        boolean z11;
        k6.e fVar;
        u0.d<List<Throwable>> dVar = this.f24179d;
        List<Throwable> b9 = dVar.b();
        h7.j.b(b9);
        List<Throwable> list = b9;
        try {
            v<ResourceType> b10 = b(eVar, i10, i11, gVar, list);
            dVar.a(list);
            j jVar = j.this;
            jVar.getClass();
            Class<?> cls = b10.get().getClass();
            k6.a aVar = k6.a.RESOURCE_DISK_CACHE;
            k6.a aVar2 = cVar.f24168a;
            i<R> iVar = jVar.f24148a;
            k6.j jVar2 = null;
            if (aVar2 != aVar) {
                k6.k e10 = iVar.e(cls);
                vVar = e10.b(jVar.f24155p, b10, jVar.f24159t, jVar.u);
                kVar = e10;
            } else {
                vVar = b10;
                kVar = null;
            }
            if (!b10.equals(vVar)) {
                b10.b();
            }
            if (iVar.f24133c.f7889b.f7856d.a(vVar.d()) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Registry registry = iVar.f24133c.f7889b;
                registry.getClass();
                k6.j a10 = registry.f7856d.a(vVar.d());
                if (a10 != null) {
                    cVar2 = a10.b(jVar.f24161w);
                    jVar2 = a10;
                } else {
                    throw new Registry.NoResultEncoderAvailableException(vVar.d());
                }
            } else {
                cVar2 = k6.c.NONE;
            }
            k6.e eVar2 = jVar.F;
            ArrayList b11 = iVar.b();
            int size = b11.size();
            int i12 = 0;
            while (true) {
                if (i12 < size) {
                    if (((o.a) b11.get(i12)).f29079a.equals(eVar2)) {
                        z11 = true;
                        break;
                    }
                    i12++;
                } else {
                    z11 = false;
                    break;
                }
            }
            if (jVar.f24160v.d(!z11, aVar2, cVar2)) {
                if (jVar2 != null) {
                    int i13 = j.a.f24167c[cVar2.ordinal()];
                    if (i13 != 1) {
                        if (i13 == 2) {
                            fVar = new x(iVar.f24133c.f7888a, jVar.F, jVar.f24156q, jVar.f24159t, jVar.u, kVar, cls, jVar.f24161w);
                        } else {
                            throw new IllegalArgumentException("Unknown strategy: " + cVar2);
                        }
                    } else {
                        fVar = new f(jVar.F, jVar.f24156q);
                    }
                    u<Z> uVar = (u) u.f24253e.b();
                    h7.j.b(uVar);
                    uVar.f24257d = false;
                    uVar.f24256c = true;
                    uVar.f24255b = vVar;
                    j.d<?> dVar2 = jVar.f24153f;
                    dVar2.f24170a = fVar;
                    dVar2.f24171b = jVar2;
                    dVar2.f24172c = uVar;
                    vVar = uVar;
                } else {
                    throw new Registry.NoResultEncoderAvailableException(vVar.get().getClass());
                }
            }
            return this.f24178c.a(vVar, gVar);
        } catch (Throwable th2) {
            dVar.a(list);
            throw th2;
        }
    }

    @NonNull
    public final v<ResourceType> b(l6.e<DataType> eVar, int i10, int i11, @NonNull k6.g gVar, List<Throwable> list) {
        List<? extends k6.i<DataType, ResourceType>> list2 = this.f24177b;
        int size = list2.size();
        v<ResourceType> vVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            k6.i<DataType, ResourceType> iVar = list2.get(i12);
            try {
                if (iVar.a(eVar.a(), gVar)) {
                    vVar = iVar.b(eVar.a(), i10, i11, gVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + iVar, e10);
                }
                list.add(e10);
            }
            if (vVar != null) {
                break;
            }
        }
        if (vVar != null) {
            return vVar;
        }
        throw new GlideException(this.f24180e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f24176a + ", decoders=" + this.f24177b + ", transcoder=" + this.f24178c + '}';
    }
}
