#![feature(stmt_expr_attributes)]
#![feature(proc_macro_hygiene)]

use rml_contracts::*;

pub struct TestStruct {
    truth: bool,
}

impl TestStruct {

    
    fn foo() -> bool {
        true
    }
}

pub fn bar() -> bool {
    TestStruct::foo()
}
