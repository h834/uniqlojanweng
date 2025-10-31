package hp;

import a2.p;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import gp.h;
import gp.i;
import gp.k;
import h1.g;
import h1.v;
import java.util.List;

/* compiled from: BindableItem.java */
@Deprecated
/* loaded from: classes2.dex */
public abstract class a<T extends v> extends i<b<T>> {
    public a() {
    }

    @Override // gp.i
    public final void k(@NonNull h hVar) {
        throw new RuntimeException("Doesn't get called");
    }

    @Override // gp.i
    public final void l(@NonNull h hVar, int i10) {
        w(((b) hVar).f16134x, i10);
    }

    @Override // gp.i
    public final void m(@NonNull h hVar, int i10, @NonNull List list, k kVar) {
        b bVar = (b) hVar;
        super.m(bVar, i10, list, kVar);
        bVar.f16134x.H();
    }

    public abstract void w(@NonNull T t7, int i10);

    @Override // gp.i
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public b<T> n(@NonNull View view) {
        v vVar;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        int i10 = v.f15074v;
        if (view != null) {
            vVar = (v) view.getTag(R.id.dataBinding);
        } else {
            vVar = null;
        }
        if (vVar == null) {
            Object tag = view.getTag();
            if (tag instanceof String) {
                DataBinderMapperImpl dataBinderMapperImpl2 = g.f15062a;
                int d5 = dataBinderMapperImpl2.d((String) tag);
                if (d5 != 0) {
                    vVar = dataBinderMapperImpl2.b(null, view, d5);
                } else {
                    throw new IllegalArgumentException(p.i("View is not a binding layout. Tag: ", tag));
                }
            } else {
                throw new IllegalArgumentException("View is not a binding layout");
            }
        }
        return new b<>(vVar);
    }

    public a(long j10) {
        super(j10);
    }
}
