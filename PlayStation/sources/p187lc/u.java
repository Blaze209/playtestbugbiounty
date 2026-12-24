package p187lc;

/* JADX INFO: compiled from: Defines.java */
/* JADX INFO: loaded from: classes2.dex */
public enum u {
    BranchData("branch_data"),
    ForceNewBranchSession("branch_force_new_session"),
    BranchLinkUsed("branch_used"),
    BranchURI("branch"),
    AutoDeepLinked("io.branch.sdk.auto_linked");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f39525q;

    u(String str) {
        this.f39525q = str;
    }

    public String d() {
        return this.f39525q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f39525q;
    }
}
