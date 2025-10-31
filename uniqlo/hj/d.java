package hj;

import org.jetbrains.annotations.NotNull;

/* compiled from: CertonaDataCollectionManager.kt */
/* loaded from: classes2.dex */
public interface d {

    /* compiled from: CertonaDataCollectionManager.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static /* synthetic */ void a(d dVar, String str, String str2, String str3, String str4, int i10) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                str4 = null;
            }
            dVar.a(str, str2, str3, str4);
        }
    }

    void a(@NotNull String str, String str2, String str3, String str4);

    void b(@NotNull r7.b bVar);
}
