package eg;

import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.Map;

/* compiled from: ModalMessage.java */
/* loaded from: classes2.dex */
public final class j extends i {

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final o f12940d;

    /* renamed from: e, reason: collision with root package name */
    public final o f12941e;

    /* renamed from: f, reason: collision with root package name */
    public final g f12942f;

    /* renamed from: g, reason: collision with root package name */
    public final a f12943g;

    @NonNull
    public final String h;

    public j() {
        throw null;
    }

    public j(e eVar, o oVar, o oVar2, g gVar, a aVar, String str, Map map) {
        super(eVar, MessageType.MODAL, map);
        this.f12940d = oVar;
        this.f12941e = oVar2;
        this.f12942f = gVar;
        this.f12943g = aVar;
        this.h = str;
    }

    @Override // eg.i
    public final g a() {
        return this.f12942f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (hashCode() != jVar.hashCode()) {
            return false;
        }
        o oVar = jVar.f12941e;
        o oVar2 = this.f12941e;
        if ((oVar2 == null && oVar != null) || (oVar2 != null && !oVar2.equals(oVar))) {
            return false;
        }
        a aVar = jVar.f12943g;
        a aVar2 = this.f12943g;
        if ((aVar2 == null && aVar != null) || (aVar2 != null && !aVar2.equals(aVar))) {
            return false;
        }
        g gVar = jVar.f12942f;
        g gVar2 = this.f12942f;
        if ((gVar2 != null || gVar == null) && ((gVar2 == null || gVar2.equals(gVar)) && this.f12940d.equals(jVar.f12940d) && this.h.equals(jVar.h))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12 = 0;
        o oVar = this.f12941e;
        if (oVar != null) {
            i10 = oVar.hashCode();
        } else {
            i10 = 0;
        }
        a aVar = this.f12943g;
        if (aVar != null) {
            i11 = aVar.hashCode();
        } else {
            i11 = 0;
        }
        g gVar = this.f12942f;
        if (gVar != null) {
            i12 = gVar.hashCode();
        }
        return this.h.hashCode() + this.f12940d.hashCode() + i10 + i11 + i12;
    }
}
