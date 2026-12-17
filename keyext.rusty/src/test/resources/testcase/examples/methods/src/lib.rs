#![feature(stmt_expr_attributes)]
#![feature(proc_macro_hygiene)]

use rml_contracts::*;

pub struct TestStruct {
    truth: bool,
}

impl TestStruct {
    #[spec {ensures(result)}]
    fn bar() -> bool {
        true
    }
}

#[spec {ensures(result)}]
pub fn foo() -> bool {
    TestStruct::bar()
}
