package eg;

import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.Map;

/* compiled from: CardMessage.java */
/* loaded from: classes2.dex */
public final class f extends i {

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final o f12927d;

    /* renamed from: e, reason: collision with root package name */
    public final o f12928e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final String f12929f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final a f12930g;
    public final a h;

    /* renamed from: i, reason: collision with root package name */
    public final g f12931i;

    /* renamed from: j, reason: collision with root package name */
    public final g f12932j;

    public f() {
        throw null;
    }

    public f(e eVar, o oVar, o oVar2, g gVar, g gVar2, String str, a aVar, a aVar2, Map map) {
        super(eVar, MessageType.CARD, map);
        this.f12927d = oVar;
        this.f12928e = oVar2;
        this.f12931i = gVar;
        this.f12932j = gVar2;
        this.f12929f = str;
        this.f12930g = aVar;
        this.h = aVar2;
    }

    @Override // eg.i
    @Deprecated
    public final g a() {
        return this.f12931i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (hashCode() != fVar.hashCode()) {
            return false;
        }
        o oVar = fVar.f12928e;
        o oVar2 = this.f12928e;
        if ((oVar2 == null && oVar != null) || (oVar2 != null && !oVar2.equals(oVar))) {
            return false;
        }
        a aVar = fVar.h;
        a aVar2 = this.h;
        if ((aVar2 == null && aVar != null) || (aVar2 != null && !aVar2.equals(aVar))) {
            return false;
        }
        g gVar = fVar.f12931i;
        g gVar2 = this.f12931i;
        if ((gVar2 == null && gVar != null) || (gVar2 != null && !gVar2.equals(gVar))) {
            return false;
        }
        g gVar3 = fVar.f12932j;
        g gVar4 = this.f12932j;
        if ((gVar4 != null || gVar3 == null) && ((gVar4 == null || gVar4.equals(gVar3)) && this.f12927d.equals(fVar.f12927d) && this.f12930g.equals(fVar.f12930g) && this.f12929f.equals(fVar.f12929f))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        o oVar = this.f12928e;
        if (oVar != null) {
            i10 = oVar.hashCode();
        } else {
            i10 = 0;
        }
        a aVar = this.h;
        if (aVar != null) {
            i11 = aVar.hashCode();
        } else {
            i11 = 0;
        }
        g gVar = this.f12931i;
        if (gVar != null) {
            i12 = gVar.hashCode();
        } else {
            i12 = 0;
        }
        g gVar2 = this.f12932j;
        if (gVar2 != null) {
            i13 = gVar2.hashCode();
        }
        return this.f12930g.hashCode() + this.f12929f.hashCode() + this.f12927d.hashCode() + i10 + i11 + i12 + i13;
    }
}
